package travel.management.system;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Verifies scoped customer changes using a headless JDBC fixture. */
public final class UpdateCustomerTest {
    private static final String EMAIL = "o'connor@example.test";
    private static final String[] VALUES = {"Passport", "A1", "O'Connor", "Other", "India", "1 'Main' St", "12345"};
    private static int checks;

    public static void main(String[] args) throws Exception {
        Fixture one = new Fixture(1, false);
        check(update(one) == 1, "one matching customer updated");
        check(one.query.equals("UPDATE customer SET id_type = ?, number = ?, name = ?, gender = ?, country = ?, address = ?, phone = ? WHERE email = ?"),
                "update scoped by bound original email, email not changed");
        List<String> expected = new ArrayList<>(Arrays.asList(VALUES));
        expected.add(EMAIL);
        check(one.parameters.equals(expected), "all values bound in order, including quoted text");
        check(one.committed && !one.rolledBack && one.statementClosed, "one row committed and statement closed");

        Fixture missing = new Fixture(0, false);
        check(update(missing) == 0, "no row is not successful");
        check(missing.rolledBack && !missing.committed && missing.statementClosed, "zero rows rolled back");

        Fixture duplicate = new Fixture(2, false);
        expectFailure(() -> update(duplicate));
        check(duplicate.rolledBack && !duplicate.committed && duplicate.statementClosed, "duplicate updates rolled back");

        Fixture error = new Fixture(1, true);
        expectFailure(() -> update(error));
        check(error.rolledBack && !error.committed && error.statementClosed, "query failure rolled back");

        Fixture blank = new Fixture(1, false);
        expectFailure(() -> UpdateCustomer.updateCustomer(blank.connection(), " ", VALUES[0], VALUES[1], VALUES[2],
                VALUES[3], VALUES[4], VALUES[5], VALUES[6]));
        check(blank.query == null && !blank.committed, "blank identity never reaches database");

        Fixture select = new Fixture(1, false);
        String[] row = UpdateCustomer.findCustomer(select.connection(), EMAIL);
        check(row.length == 8 && EMAIL.equals(row[0]) && "field8".equals(row[7]), "all customer fields read");
        check(select.query.endsWith("WHERE email = ?") && select.parameters.equals(List.of(EMAIL)), "customer lookup uses bound email");
        check(select.statementClosed && select.rowsClosed, "lookup resources closed");

        Fixture empty = new Fixture(0, false);
        check(UpdateCustomer.findCustomer(empty.connection(), EMAIL) == null, "missing record returns null");
        check(empty.statementClosed && empty.rowsClosed, "empty lookup resources closed");

        Fixture ambiguous = new Fixture(2, false);
        expectFailure(() -> UpdateCustomer.findCustomer(ambiguous.connection(), EMAIL));
        check(ambiguous.statementClosed && ambiguous.rowsClosed, "ambiguous lookup resources closed");

        System.out.println("UpdateCustomerTest: " + checks + " checks passed");
    }

    private static int update(Fixture f) throws SQLException {
        return UpdateCustomer.updateCustomer(f.connection(), EMAIL, VALUES[0], VALUES[1], VALUES[2],
                VALUES[3], VALUES[4], VALUES[5], VALUES[6]);
    }

    private static void check(boolean ok, String explanation) {
        if (!ok) throw new AssertionError(explanation);
        checks++;
    }

    @FunctionalInterface private interface SqlAction { void run() throws SQLException; }
    private static void expectFailure(SqlAction action) throws Exception {
        try { action.run(); throw new AssertionError("Expected SQL failure"); }
        catch (SQLException expected) { checks++; }
    }

    private static <T> T proxy(Class<T> type, InvocationHandler handler) {
        return type.cast(Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[]{type}, handler));
    }

    private static final class Fixture {
        final int count;
        final boolean error;
        int cursor;
        boolean autoCommit = true, committed, rolledBack, statementClosed, rowsClosed;
        String query;
        final List<String> parameters = new ArrayList<>();
        Fixture(int count, boolean error) { this.count = count; this.error = error; }

        Connection connection() {
            return proxy(Connection.class, (p, m, a) -> switch (m.getName()) {
                case "getAutoCommit" -> autoCommit;
                case "setAutoCommit" -> { autoCommit = (Boolean) a[0]; yield null; }
                case "prepareStatement" -> { query = (String) a[0]; yield statement(); }
                case "commit" -> { check(!autoCommit && statementClosed, "statement closed before commit"); committed = true; yield null; }
                case "rollback" -> { check(!autoCommit, "rollback within transaction"); rolledBack = true; yield null; }
                default -> throw new AssertionError(m.getName());
            });
        }

        PreparedStatement statement() {
            return proxy(PreparedStatement.class, (p, m, a) -> switch (m.getName()) {
                case "setString" -> {
                    check((Integer) a[0] == parameters.size() + 1, "parameters bound in sequence");
                    parameters.add((String) a[1]); yield null;
                }
                case "executeUpdate" -> {
                    check(!autoCommit, "update inside transaction");
                    if (error) throw new SQLException("simulated database failure");
                    yield count;
                }
                case "executeQuery" -> rows();
                case "close" -> { statementClosed = true; yield null; }
                default -> throw new AssertionError(m.getName());
            });
        }

        ResultSet rows() {
            return proxy(ResultSet.class, (p, m, a) -> switch (m.getName()) {
                case "next" -> ++cursor <= count;
                case "getString" -> ((Integer) a[0]) == 1 ? EMAIL : "field" + a[0];
                case "close" -> { rowsClosed = true; yield null; }
                default -> throw new AssertionError(m.getName());
            });
        }
    }
}
