package travel.management.system;
import java.lang.reflect.Proxy;
import java.sql.*;
import java.util.Arrays;
public class BookingLookupTest {
    private static int checks;
    private static final String EMAIL = "o'connor@example.test";
    static class Fixture {
        int cursor = -1; boolean statementClosed, rowsClosed, bound; String query;
        final String[][] rows; final boolean fail;
        Fixture(String[][] rows, boolean fail) {this.rows=rows;this.fail=fail;}
        <T> T proxy(Class<T> type, java.lang.reflect.InvocationHandler handler) {
            return type.cast(Proxy.newProxyInstance(type.getClassLoader(),new Class<?>[]{type},handler));
        }
        Connection connection() {
            ResultSet rs=proxy(ResultSet.class,(p,m,a)->switch(m.getName()) {
                case "next" -> { if(fail) throw new SQLException("simulated read failure"); yield ++cursor<rows.length; }
                case "getString" -> rows[cursor][(Integer)a[0]-1];
                case "close" -> { rowsClosed=true; yield null; }
                default -> throw new AssertionError(m.getName());
            });
            PreparedStatement ps=proxy(PreparedStatement.class,(p,m,a)->switch(m.getName()){
                case "setString" -> { check((Integer)a[0]==1 && EMAIL.equals(a[1]),"bind exact email");bound=true;yield null; }
                case "executeQuery" -> { check(bound,"bind before executing");yield rs; }
                case "close" -> {statementClosed=true;yield null;}
                default -> throw new AssertionError(m.getName());
            });
            return proxy(Connection.class,(p,m,a)->switch(m.getName()){
                case "prepareStatement" -> {query=(String)a[0];yield ps;}
                default -> throw new AssertionError(m.getName());
            });
        }
    }
    static void check(boolean pass,String label) { if(!pass) throw new AssertionError(label);checks++; }
    static String[] run(boolean hotel, Fixture f) throws SQLException {
        return hotel ? ViewBookedHotel.findBooking(f.connection(),EMAIL) : ViewPackage.findBooking(f.connection(),EMAIL);
    }
    static void verify(boolean hotel) throws Exception {
        int n=hotel?10:7;
        String[] row=new String[n]; for(int i=0;i<n;i++)row[i]="col"+i;
        row[0]=EMAIL; row[n-1]=null;
        Fixture found=new Fixture(new String[][]{row},false);
        check(Arrays.equals(row, run(hotel,found)),"all columns mapped");
        check(found.query.endsWith("WHERE email = ?") && !found.query.contains(EMAIL),"parameter placeholder");
        check(found.query.contains(hotel?"FROM bookHotel":"FROM bookPackage"),"correct table");
        check(found.rowsClosed && found.statementClosed,"resources closed");
        Fixture empty=new Fixture(new String[0][n],false);
        check(run(hotel,empty)==null,"no booking");
        check(empty.rowsClosed && empty.statementClosed,"resources closed on empty");
        Fixture failed=new Fixture(new String[0][n],true);
        try {run(hotel,failed);throw new AssertionError("expected SQLException");}
        catch(SQLException expected) {check(failed.rowsClosed && failed.statementClosed,"resources closed on failure");}
    }
    public static void main(String[] args) throws Exception {
        verify(false);verify(true);System.out.println("BookingLookupTest: "+checks+" checks passed");
    }
}
