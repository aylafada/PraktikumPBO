
package id.ac.polinema.backend;

import java.sql.*;

public class DBHelper {
    // Sesuaikan dengan pengaturan PostgreSQL di komputer Anda
    private static final String URL = "jdbc:postgresql://localhost:5432/dbperpus";
    private static final String USER = "postgres";
    private static final String PASS = "12345678";

    // Method reusable untuk membuka koneksi
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void cekDatabase() {
    String sql = """
        SELECT
            current_database(),
            current_schema(),
            to_regclass('public.kategori')
        """;

    try (var c = getConnection();
         var ps = c.prepareStatement(sql);
         var rs = ps.executeQuery()) {

        if (rs.next()) {
            System.out.println("Database: " + rs.getString(1));
            System.out.println("Schema: " + rs.getString(2));
            System.out.println("Tabel kategori: " + rs.getString(3));
        }

        String sqlTabel = """
            SELECT table_schema, table_name
            FROM information_schema.tables
            WHERE table_schema = 'public'
            ORDER BY table_name
            """;

        try (var ps2 = c.prepareStatement(sqlTabel);
             var rs2 = ps2.executeQuery()) {

            System.out.println("Daftar tabel dari Java:");

            while (rs2.next()) {
                System.out.println(
                    rs2.getString("table_schema") + "." +
                    rs2.getString("table_name")
                );
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    // Mengisi tanda tanya (?) pada query secara berurutan
    private static void isiParameter(PreparedStatement ps, Object... params)
            throws SQLException {
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }

    // INSERT lalu mengembalikan id yang dibuat otomatis oleh database
    public static int insertQueryGetId(String sql, Object... params) {
        try (var c = getConnection();
             var ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isiParameter(ps, params);
            ps.executeUpdate();

            try (var rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : -1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    // UPDATE atau DELETE, mengembalikan true jika berhasil
    public static boolean executeQuery(String sql, Object... params) {
        try (var c = getConnection();
             var ps = c.prepareStatement(sql)) {
            isiParameter(ps, params);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
