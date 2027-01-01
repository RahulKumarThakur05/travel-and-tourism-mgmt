package travel.management.system;

import java.sql.Types;
import java.util.Objects;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetMetaDataImpl;
import javax.sql.rowset.RowSetProvider;
import javax.swing.table.TableModel;

/** Headless regression checks for customer-table conversion without MySQL. */
public final class DbUtilsTest {
    private static int checks;

    public static void main(String[] args) throws Exception {
        TableModel populated;
        try (CachedRowSet rows = newRows()) {
            rows.moveToInsertRow();
            rows.updateInt(1, 42);
            rows.updateString(2, "Demo Customer");
            rows.updateNull(3);
            rows.insertRow();
            rows.moveToCurrentRow();
            rows.beforeFirst();
            populated = DbUtils.resultSetToTableModel(rows);
        }

        // The model must remain usable after the underlying rows are closed.
        equal(1, populated.getRowCount(), "row count");
        equal(3, populated.getColumnCount(), "column count");
        equal("Customer ID", populated.getColumnName(0), "column alias");
        equal("Name", populated.getColumnName(1), "name label");
        equal("Phone", populated.getColumnName(2), "phone label");
        equal(42, populated.getValueAt(0, 0), "numeric value");
        equal("Demo Customer", populated.getValueAt(0, 1), "text value");
        equal(null, populated.getValueAt(0, 2), "SQL NULL remains null");
        for (int col = 0; col < populated.getColumnCount(); col++) {
            equal(false, populated.isCellEditable(0, col), "read-only column " + col);
        }

        try (CachedRowSet empty = newRows()) {
            TableModel model = DbUtils.resultSetToTableModel(empty);
            equal(0, model.getRowCount(), "empty result");
            equal(3, model.getColumnCount(), "empty result retains metadata");
            equal("Customer ID", model.getColumnName(0), "empty result retains alias");
        }

        System.out.println("DbUtilsTest: " + checks + " checks passed");
    }

    private static CachedRowSet newRows() throws Exception {
        RowSetMetaDataImpl metadata = new RowSetMetaDataImpl();
        metadata.setColumnCount(3);
        metadata.setColumnName(1, "customer_id");
        metadata.setColumnLabel(1, "Customer ID");
        metadata.setColumnType(1, Types.INTEGER);
        metadata.setColumnName(2, "customer_name");
        metadata.setColumnLabel(2, "Name");
        metadata.setColumnType(2, Types.VARCHAR);
        metadata.setColumnName(3, "phone");
        metadata.setColumnLabel(3, "Phone");
        metadata.setColumnType(3, Types.VARCHAR);
        metadata.setNullable(3, java.sql.ResultSetMetaData.columnNullable);

        CachedRowSet rows = RowSetProvider.newFactory().createCachedRowSet();
        rows.setMetaData(metadata);
        return rows;
    }

    private static void equal(Object expected, Object actual, String message) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
        checks++;
    }
}
