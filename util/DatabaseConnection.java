package util;

import java.sql.*;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class DatabaseConnection {
    private static final String CONFIG_FILE = "database/config.properties";
    private static Connection connection = null;
    
    // Default configuration for H2 embedded database
    private static String DB_URL = "jdbc:h2:./database/airline_management;AUTO_SERVER=TRUE;DB_CLOSE_DELAY=-1";
    private static String DB_USER = "sa";
    private static String DB_PASSWORD = "";
    private static String DB_DRIVER = "org.h2.Driver";
    
    static {
        loadConfiguration();
        initializeDatabase();
    }
    
    private static void loadConfiguration() {
        try {
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream(CONFIG_FILE);
            props.load(fis);
            fis.close();
            
            DB_URL = props.getProperty("db.url", DB_URL);
            DB_USER = props.getProperty("db.user", DB_USER);
            DB_PASSWORD = props.getProperty("db.password", DB_PASSWORD);
            DB_DRIVER = props.getProperty("db.driver", DB_DRIVER);
            
            System.out.println("Database configuration loaded from " + CONFIG_FILE);
        } catch (IOException e) {
            System.out.println("Using default H2 database configuration");
        }
    }
    
    private static void initializeDatabase() {
        try {
            Class.forName(DB_DRIVER);
            System.out.println("Database driver loaded: " + DB_DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("Database driver not found: " + DB_DRIVER);
            e.printStackTrace();
        }
    }
    
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("Database connection established: " + DB_URL);
        }
        return connection;
    }
    
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection: " + e.getMessage());
        }
    }
    
    public static void executeScript(String scriptPath) {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            String script = readScriptFile(scriptPath);

            // Split by semicolon but handle multi-line statements
            StringBuilder currentStatement = new StringBuilder();
            String[] lines = script.split("\n");

            for (String line : lines) {
                line = line.trim();

                // Skip empty lines and comments
                if (line.isEmpty() || line.startsWith("--")) {
                    continue;
                }

                currentStatement.append(line).append(" ");

                // If line ends with semicolon, execute the statement
                if (line.endsWith(";")) {
                    String statement = currentStatement.toString().trim();
                    if (!statement.isEmpty()) {
                        // Remove the trailing semicolon
                        statement = statement.substring(0, statement.length() - 1);

                        try {
                            stmt.execute(statement);
                            System.out.println("Executed: " + statement.substring(0, Math.min(50, statement.length())) + "...");
                        } catch (SQLException e) {
                            // Ignore errors for DROP statements and continue
                            if (!statement.toUpperCase().startsWith("DROP")) {
                                System.err.println("Error executing statement: " + statement.substring(0, Math.min(100, statement.length())) + "...");
                                System.err.println("Error: " + e.getMessage());
                            }
                        }
                    }
                    currentStatement = new StringBuilder();
                }
            }

            System.out.println("Database script executed successfully: " + scriptPath);
        } catch (SQLException | IOException e) {
            System.err.println("Error executing database script: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static String readScriptFile(String scriptPath) throws IOException {
        StringBuilder content = new StringBuilder();
        try (java.io.BufferedReader reader = new java.io.BufferedReader(
                new java.io.FileReader(scriptPath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }
        return content.toString();
    }
    
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            DatabaseMetaData metaData = conn.getMetaData();
            System.out.println("Connected to: " + metaData.getDatabaseProductName() + 
                             " " + metaData.getDatabaseProductVersion());
            return true;
        } catch (SQLException e) {
            System.err.println("Database connection test failed: " + e.getMessage());
            return false;
        }
    }
    
    public static void initializeTables() {
        executeScript("database/schema.sql");
    }
    
    // Utility method for safe resource cleanup
    public static void closeResources(ResultSet rs, PreparedStatement ps) {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        } catch (SQLException e) {
            System.err.println("Error closing database resources: " + e.getMessage());
        }
    }
    
    public static void closeResources(ResultSet rs, PreparedStatement ps, Connection conn) {
        closeResources(rs, ps);
        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            System.err.println("Error closing database connection: " + e.getMessage());
        }
    }
    
    // Transaction management
    public static void beginTransaction(Connection conn) throws SQLException {
        conn.setAutoCommit(false);
    }
    
    public static void commitTransaction(Connection conn) throws SQLException {
        conn.commit();
        conn.setAutoCommit(true);
    }
    
    public static void rollbackTransaction(Connection conn) {
        try {
            conn.rollback();
            conn.setAutoCommit(true);
        } catch (SQLException e) {
            System.err.println("Error rolling back transaction: " + e.getMessage());
        }
    }
}
