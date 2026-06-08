package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import model.Book;
import database.DBConnection;

public class BookDAO {

    public void addBook(Book book) {

        String sql =
                "INSERT INTO books(title, author, available) VALUES (?, ?, ?)";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setBoolean(3, book.isAvailable());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Added Successfully");
            }

            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewBooks() {

    String sql = "SELECT * FROM books";

    try {

        Connection connection =
                DBConnection.getConnection();

        PreparedStatement ps =
                connection.prepareStatement(sql);

        ResultSet rs =
                ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt("id")
                    + " | "
                    + rs.getString("title")
                    + " | "
                    + rs.getString("author")
                    + " | "
                    + rs.getBoolean("available")
            );
        }

        connection.close();

    } catch (SQLException e) {

        e.printStackTrace();
    }
}

     public Book findBookById(int id) {

    String sql =
            "SELECT * FROM books WHERE id = ?";

    try {

        Connection connection =
                DBConnection.getConnection();

        PreparedStatement ps =
                connection.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs =
                ps.executeQuery();

        if (rs.next()) {

            return new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getBoolean("available")
            );
        }

        connection.close();

    } catch (SQLException e) {

        e.printStackTrace();
    }

    return null;
}
    
    public void deleteBook(int id) {

    String sql =
            "DELETE FROM books WHERE id = ?";

    try {

        Connection connection =
                DBConnection.getConnection();

        PreparedStatement ps =
                connection.prepareStatement(sql);

        ps.setInt(1, id);

        int rowsAffected =
                ps.executeUpdate();

        if (rowsAffected > 0) {

            System.out.println(
                    "Book deleted successfully!"
            );

        } else {

            System.out.println(
                    "Book not found!"
            );
        }

        connection.close();

    } catch (SQLException e) {

        e.printStackTrace();
    }
}
   public void issueBook(int id) {

    String sql =
            "UPDATE books SET available = false WHERE id = ?";

    try {

        Connection connection =
                DBConnection.getConnection();

        PreparedStatement ps =
                connection.prepareStatement(sql);

        ps.setInt(1, id);

        int rowsAffected =
                ps.executeUpdate();

        if(rowsAffected > 0) {

            System.out.println(
                    "Book issued successfully!"
            );

        } else {

            System.out.println(
                    "Book not found!"
            );
        }

        connection.close();

    } catch(SQLException e) {

        e.printStackTrace();
    }
}
public void returnBook(int id) {

    String sql =
            "UPDATE books SET available = true WHERE id = ?";

    try {

        Connection connection =
                DBConnection.getConnection();

        PreparedStatement ps =
                connection.prepareStatement(sql);

        ps.setInt(1, id);

        int rowsAffected =
                ps.executeUpdate();

        if(rowsAffected > 0) {

            System.out.println(
                    "Book returned successfully!"
            );

        } else {

            System.out.println(
                    "Book not found!"
            );
        }

        connection.close();

    } catch(SQLException e) {

        e.printStackTrace();
    }
}
}