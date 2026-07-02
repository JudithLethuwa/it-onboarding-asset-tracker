import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AssetDAO {

    public int addAsset(String assetTag, String assetType) {
        String sql = "INSERT INTO assets (asset_tag, asset_type, status) VALUES (?, ?, 'In Stock')";
        try (Connection conn = Database.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, assetTag);
            ps.setString(2, assetType);
            ps.executeUpdate();
            try (Statement stmt = conn.createStatement();
                 ResultSet keys = stmt.executeQuery("SELECT last_insert_rowid()")) {
                if (keys.next()) return keys.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Error adding asset: " + e.getMessage());
        }
        return -1;
    }

    /** Joins assets to employees so we can display who has what. */
    public List<Asset> getAllAssets() {
        List<Asset> list = new ArrayList<>();
        String sql = """
            SELECT a.id, a.asset_tag, a.asset_type, a.status,
                   a.assigned_employee_id, e.full_name
            FROM assets a
            LEFT JOIN employees e ON a.assigned_employee_id = e.id
            ORDER BY a.id
            """;
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching assets: " + e.getMessage());
        }
        return list;
    }

    public boolean assignAssetToEmployee(int assetId, int employeeId) {
        String sql = "UPDATE assets SET assigned_employee_id = ?, status = 'Assigned' WHERE id = ?";
        try (Connection conn = Database.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, employeeId);
            ps.setInt(2, assetId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error assigning asset: " + e.getMessage());
            return false;
        }
    }

    public boolean returnAsset(int assetId) {
        String sql = "UPDATE assets SET assigned_employee_id = NULL, status = 'In Stock' WHERE id = ?";
        try (Connection conn = Database.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, assetId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error returning asset: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteAsset(int id) {
        String sql = "DELETE FROM assets WHERE id = ?";
        try (Connection conn = Database.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting asset: " + e.getMessage());
            return false;
        }
    }

    /** Simple aggregate query: counts assets per status, mirrors a Power BI summary card. */
    public void printInventorySummary() {
        String sql = "SELECT status, COUNT(*) as total FROM assets GROUP BY status";
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- Inventory Summary ---");
            while (rs.next()) {
                System.out.printf("%-12s : %d%n", rs.getString("status"), rs.getInt("total"));
            }
        } catch (SQLException e) {
            System.out.println("Error generating summary: " + e.getMessage());
        }
    }

    private Asset mapRow(ResultSet rs) throws SQLException {
        int employeeId = rs.getInt("assigned_employee_id");
        Integer empIdObj = rs.wasNull() ? null : employeeId;
        return new Asset(
                rs.getInt("id"),
                rs.getString("asset_tag"),
                rs.getString("asset_type"),
                rs.getString("status"),
                empIdObj,
                rs.getString("full_name")
        );
    }
}
