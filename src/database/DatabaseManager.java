package database;

import java.sql.*;

public class DatabaseManager {

    private static final String DB_URL =
            "jdbc:sqlite:library.db";
    private Connection connection;

    public DatabaseManager() {
        try {
            connection = DriverManager.getConnection(DB_URL);
            System.out.println("Database connected!");
            createTables();
        } catch (SQLException e) {
            System.out.println("DB Error: " + e.getMessage());
        }
    }

    private void createTables() throws SQLException {
        Statement stmt = connection.createStatement();

        // USERS TABLE
        stmt.execute(
                "CREATE TABLE IF NOT EXISTS users (" +
                        "userId TEXT PRIMARY KEY," +
                        "name TEXT," +
                        "username TEXT UNIQUE," +
                        "password TEXT," +
                        "role TEXT," +
                        "department TEXT," +
                        "year INTEGER)");

        // BOOKS TABLE
        stmt.execute(
                "CREATE TABLE IF NOT EXISTS books (" +
                        "bookId TEXT PRIMARY KEY," +
                        "title TEXT," +
                        "author TEXT," +
                        "isbn TEXT," +
                        "bookType TEXT," +
                        "isAvailable INTEGER," +
                        "extraInfo TEXT)");

        // TRANSACTIONS TABLE
        stmt.execute(
                "CREATE TABLE IF NOT EXISTS transactions (" +
                        "transactionId TEXT PRIMARY KEY," +
                        "studentId TEXT," +
                        "bookId TEXT," +
                        "issueDate TEXT," +
                        "dueDate TEXT," +
                        "returnDate TEXT," +
                        "status TEXT)");

        // FINES TABLE
        stmt.execute(
                "CREATE TABLE IF NOT EXISTS fines (" +
                        "fineId TEXT PRIMARY KEY," +
                        "transactionId TEXT," +
                        "studentId TEXT," +
                        "daysOverdue INTEGER," +
                        "fineAmount REAL," +
                        "isPaid INTEGER)");

        System.out.println("All tables created!");
        stmt.close();
    }

    // SAVE USER
    public void saveUser(String userId, String name,
                         String username, String password,
                         String role, String department,
                         int year) {
        String sql = "INSERT OR IGNORE INTO users VALUES" +
                "(?,?,?,?,?,?,?)";
        try {
            PreparedStatement ps =
                    connection.prepareStatement(sql);
            ps.setString(1, userId);
            ps.setString(2, name);
            ps.setString(3, username);
            ps.setString(4, password);
            ps.setString(5, role);
            ps.setString(6, department);
            ps.setInt(7, year);
            ps.executeUpdate();
            ps.close();
            System.out.println("User saved: " + name);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // SAVE BOOK
    public void saveBook(String bookId, String title,
                         String author, String isbn,
                         String bookType, String extraInfo) {
        String sql = "INSERT OR IGNORE INTO books VALUES" +
                "(?,?,?,?,?,?,?)";
        try {
            PreparedStatement ps =
                    connection.prepareStatement(sql);
            ps.setString(1, bookId);
            ps.setString(2, title);
            ps.setString(3, author);
            ps.setString(4, isbn);
            ps.setString(5, bookType);
            ps.setInt(6, 1);
            ps.setString(7, extraInfo);
            ps.executeUpdate();
            ps.close();
            System.out.println("Book saved: " + title);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // UPDATE BOOK AVAILABILITY
    public void updateBookAvailability(String bookId,
                                       boolean isAvailable) {
        String sql = "UPDATE books SET isAvailable=? " +
                "WHERE bookId=?";
        try {
            PreparedStatement ps =
                    connection.prepareStatement(sql);
            ps.setInt(1, isAvailable ? 1 : 0);
            ps.setString(2, bookId);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // SAVE TRANSACTION
    public void saveTransaction(String transId,
                                String studentId,
                                String bookId,
                                String issueDate,
                                String dueDate) {
        String sql = "INSERT INTO transactions VALUES" +
                "(?,?,?,?,?,?,?)";
        try {
            PreparedStatement ps =
                    connection.prepareStatement(sql);
            ps.setString(1, transId);
            ps.setString(2, studentId);
            ps.setString(3, bookId);
            ps.setString(4, issueDate);
            ps.setString(5, dueDate);
            ps.setString(6, null);
            ps.setString(7, "ACTIVE");
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // UPDATE TRANSACTION ON RETURN
    public void updateTransaction(String transId,
                                  String returnDate,
                                  String status) {
        String sql = "UPDATE transactions SET " +
                "returnDate=?, status=? " +
                "WHERE transactionId=?";
        try {
            PreparedStatement ps =
                    connection.prepareStatement(sql);
            ps.setString(1, returnDate);
            ps.setString(2, status);
            ps.setString(3, transId);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // SAVE FINE
    public void saveFine(String fineId,
                         String transId,
                         String studentId,
                         long daysOverdue,
                         double fineAmount) {
        String sql = "INSERT INTO fines VALUES(?,?,?,?,?,?)";
        try {
            PreparedStatement ps =
                    connection.prepareStatement(sql);
            ps.setString(1, fineId);
            ps.setString(2, transId);
            ps.setString(3, studentId);
            ps.setLong(4, daysOverdue);
            ps.setDouble(5, fineAmount);
            ps.setInt(6, 0);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // UPDATE FINE AS PAID
    public void markFinePaid(String fineId) {
        String sql = "UPDATE fines SET isPaid=1 " +
                "WHERE fineId=?";
        try {
            PreparedStatement ps =
                    connection.prepareStatement(sql);
            ps.setString(1, fineId);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // GET ALL BOOKS
    public ResultSet getAllBooks() {
        try {
            Statement stmt = connection.createStatement();
            return stmt.executeQuery(
                    "SELECT * FROM books");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

    // GET ALL TRANSACTIONS
    public ResultSet getAllTransactions() {
        try {
            Statement stmt = connection.createStatement();
            return stmt.executeQuery(
                    "SELECT * FROM transactions");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

    // GET STUDENT TRANSACTIONS
    public ResultSet getStudentTransactions(String studentId) {
        try {
            PreparedStatement ps = connection.prepareStatement(
                    "SELECT * FROM transactions " +
                            "WHERE studentId=? AND status='ACTIVE'");
            ps.setString(1, studentId);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

    // GET UNPAID FINES
    public ResultSet getUnpaidFines() {
        try {
            Statement stmt = connection.createStatement();
            return stmt.executeQuery(
                    "SELECT * FROM fines WHERE isPaid=0");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

    // CHECK LOGIN
    public ResultSet checkLogin(String username,
                                String password) {
        try {
            PreparedStatement ps = connection.prepareStatement(
                    "SELECT * FROM users WHERE " +
                            "username=? AND password=?");
            ps.setString(1, username);
            ps.setString(2, password);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

    public Connection getConnection() { return connection; }
}