import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * TestDB - Comprehensive Database Connection and Phase 2 Testing
 * 
 * This class tests the database connection and runs Phase 2 operations.
 * It verifies that the database is properly configured and all tables are created.
 */
public class TestDB {

    private static final String URL = "jdbc:mysql://localhost:3306/BDDCMS_DB?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        System.out.println("=" .repeat(80));
        System.out.println("BDDCMS DATABASE CONNECTION TEST");
        System.out.println("=".repeat(80));

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
            // Test 1: Basic Connection
            System.out.println("\n[TEST 1] Database Connection");
            System.out.println("✓ Connected to: " + connection.getMetaData().getURL());
            System.out.println("✓ Database Product: " + connection.getMetaData().getDatabaseProductName());
            System.out.println("✓ Driver: " + connection.getMetaData().getDriverName());

            // Test 2: Check if database is selected
            System.out.println("\n[TEST 2] Current Database");
            String currentDB = getCurrentDatabase(connection);
            System.out.println("✓ Current Database: " + currentDB);

            // Test 3: List all tables
            System.out.println("\n[TEST 3] Tables in Database");
            listTables(connection);

            // Test 4: Quick Table Count Check
            System.out.println("\n[TEST 4] Record Count in Each Table");
            displayTableCounts(connection);

            // Test 5: Sample Query
            System.out.println("\n[TEST 5] Sample Query - Eligible Donors");
            displayEligibleDonors(connection);

            System.out.println("\n" + "=".repeat(80));
            System.out.println("✓ ALL TESTS PASSED - DATABASE IS READY FOR PHASE 2");
            System.out.println("=".repeat(80));
            System.out.println("\nTo run Phase 2 complete testing, execute:");
            System.out.println("  mvn exec:java -Dexec.mainClass='com.bddcms.Phase2Test'");

        } catch (Exception e) {
            System.err.println("\n✗ CONNECTION FAILED:");
            System.err.println("Error: " + e.getMessage());
            System.err.println("\nTroubleshooting steps:");
            System.err.println("1. Ensure MySQL server is running on localhost:3306");
            System.err.println("2. Verify credentials (root:root)");
            System.err.println("3. Ensure BDDCMS_DB database exists");
            System.err.println("4. Run database.sql to create tables");
            e.printStackTrace();
        }
    }

    private static String getCurrentDatabase(Connection conn) throws Exception {
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT DATABASE()")) {
            if (rs.next()) {
                return rs.getString(1);
            }
        }
        return "Unknown";
    }

    private static void listTables(Connection conn) throws Exception {
        try (Statement stmt = conn.createStatement();
             ResultSet rs = conn.getMetaData().getTables(null, null, "%", new String[]{"TABLE"})) {
            int count = 0;
            while (rs.next()) {
                String tableName = rs.getString("TABLE_NAME");
                System.out.println("  ✓ " + tableName);
                count++;
            }
            System.out.println("Total tables: " + count);
        }
    }

    private static void displayTableCounts(Connection conn) throws Exception {
        String[] tables = { "DONOR", "DONATION_CAMP", "DONATION", "ALLOCATION", "DONATION_TRANSACTION" };
        try (Statement stmt = conn.createStatement()) {
            for (String table : tables) {
                try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as count FROM " + table)) {
                    if (rs.next()) {
                        System.out.println("  " + String.format("%-25s", table) + ": " + rs.getInt("count") + " records");
                    }
                }
            }
        }
    }

    private static void displayEligibleDonors(Connection conn) throws Exception {
        String query = "SELECT donor_id, donor_name, blood_group FROM DONOR WHERE eligibility_status = 'Eligible' LIMIT 5";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("  %-5s %-25s %-12s\n", "ID", "Name", "Blood Group");
            System.out.println("  " + "-".repeat(45));

            int count = 0;
            while (rs.next()) {
                System.out.printf("  %-5d %-25s %-12s\n",
                    rs.getInt("donor_id"),
                    rs.getString("donor_name"),
                    rs.getString("blood_group"));
                count++;
            }

            if (count == 0) {
                System.out.println("  No eligible donors found.");
            }
        }
    }
}
