import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private final String url = "jdbc:postgresql://localhost:5432/3Charity";
    private final String user = "postgres";
    private final String password = "1234";
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    //create
    public void insertDonor(Donor donor) {
        String sql = "INSERT INTO Donor (name, contactEmail, isAnonymous) VALUES (?, ?, ?)";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, donor.getName());
            pstmt.setString(2, donor.getContactEmail());
            pstmt.setBoolean(3, donor.isAnonymous());
            pstmt.executeUpdate();
            System.out.println("donor saved!");

        } catch (SQLException e) {
            System.out.println("insert failed: " + e.getMessage());
        }
    }

    //read
    public List<Donor> getAllDonors() {
        List<Donor> donors = new ArrayList<>();
        String sql = "SELECT * FROM Donor";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                donors.add(new Donor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("contactEmail"),
                        rs.getBoolean("isAnonymous")
                ));
            }
        } catch (SQLException e) {
            System.out.println("fetch failed: " + e.getMessage());
        }
        return donors;
    }

    //sorting
    public List<Donor> getAllDonorsSorted() {
        List<Donor> donors = new ArrayList<>();
        String sql = "SELECT * FROM Donor ORDER BY id DESC";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                donors.add(new Donor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("contactEmail"),
                        rs.getBoolean("isAnonymous")
                ));
            }
        } catch (SQLException e) {
            System.out.println("sorted fetch failed: " + e.getMessage());
        }
        return donors;
    }

    //update
    public void updateDonorEmail(int id, String newEmail) {
        String sql = "UPDATE Donor SET contactEmail = ? WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newEmail);
            pstmt.setInt(2, id);
            int rows = pstmt.executeUpdate();

            if (rows > 0) System.out.println("email updated!");
            else System.out.println("donor not found!");

        } catch (SQLException e) {
            System.out.println("update failed: " + e.getMessage());
        }
    }

    //delete
    public void deleteDonor(int id) {
        String sql = "DELETE FROM Donor WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();

            if (rows > 0) System.out.println("donor deleted!");
            else System.out.println("donor not found!");

        } catch (SQLException e) {
            System.out.println("delete failed: " + e.getMessage());
        }
    }
}