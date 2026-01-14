import java.sql.*;
import java.util.ArrayList;

public class DB {
    private final String url = "jdbc:postgresql://localhost:5432/library";
    private final String user = "postgres";
    private final String password = "your_password";

    public Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println("Connection error: " + e.getMessage());
        }
        return conn;
    }

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS items (" +
                "id INT PRIMARY KEY, " +
                "type VARCHAR(20), " +
                "title VARCHAR(255), " +
                "author VARCHAR(100), " +
                "issue_number INT, " +
                "is_taken BOOLEAN" +
                ")";
        try (Connection conn = this.connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error creating table: " + e.getMessage());
        }
    }

    public void addItem(LibraryItem item) {
        String sql = "INSERT INTO items(id, type, title, author, issue_number, is_taken) VALUES(?,?,?,?,?,?)";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, item.getId());
            pstmt.setString(3, item.getTitle());
            pstmt.setBoolean(6, item.isTaken());

            if (item instanceof Book) {
                pstmt.setString(2, "Book");
                pstmt.setString(4, ((Book) item).getAuthor());
                pstmt.setObject(5, null);
            } else if (item instanceof Magazine) {
                pstmt.setString(2, "Magazine");
                pstmt.setObject(4, null);
                pstmt.setInt(5, ((Magazine) item).getIssueNumber());
            }

            pstmt.executeUpdate();
            System.out.println("Saved to Database: " + item.getTitle());

        } catch (SQLException e) {
            // This prints if the ID already exists, which is fine
            System.out.println("Note: Item ID " + item.getId() + " already exists.");
        }
    }

    public ArrayList<LibraryItem> getAllItems() {
        ArrayList<LibraryItem> list = new ArrayList<>();
        String sql = "SELECT * FROM items";

        try (Connection conn = this.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String type = rs.getString("type");
                String title = rs.getString("title");
                boolean isTaken = rs.getBoolean("is_taken");

                LibraryItem item = null;
                if ("Book".equals(type)) {
                    String author = rs.getString("author");
                    item = new Book(id, title, author);
                } else if ("Magazine".equals(type)) {
                    int issueNum = rs.getInt("issue_number");
                    item = new Magazine(id, title, issueNum);
                }

                if (item != null) {
                    item.setTaken(isTaken);
                    list.add(item);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error loading items: " + e.getMessage());
        }
        return list;
    }

    public void updateStatus(int id, boolean isTaken) {
        String sql = "UPDATE items SET is_taken = ? WHERE id = ?";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setBoolean(1, isTaken);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteItem(int id) {
        String sql = "DELETE FROM items WHERE id = ?";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}