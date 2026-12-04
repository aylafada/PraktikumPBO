
package id.ac.polinema.backend;

import java.sql.*;
import java.util.ArrayList;

public class Kategori {
    private int idKategori;
    private String nama;
    private String keterangan;

    public Kategori() {
    }

    public Kategori(String nama, String keterangan) {
        this.nama = nama;
        this.keterangan = keterangan;
    }

    public int getIdKategori() { return idKategori; }
    public void setIdKategori(int idKategori) { this.idKategori = idKategori; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }

    public Kategori getById(int id) {
        Kategori kat = new Kategori();
        String sql = "SELECT * FROM public.kategori WHERE idkategori = ?";

        try (var c = DBHelper.getConnection();
             var ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (var rs = ps.executeQuery()) {
                if (rs.next()) {
                    kat.setIdKategori(rs.getInt("idkategori"));
                    kat.setNama(rs.getString("nama"));
                    kat.setKeterangan(rs.getString("keterangan"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kat;
    }

    public ArrayList<Kategori> getAll() {
        ArrayList<Kategori> list = new ArrayList<>();
        String sql = "SELECT * FROM public.kategori ORDER BY idkategori";

        try (var c = DBHelper.getConnection();
             var ps = c.prepareStatement(sql);
             var rs = ps.executeQuery()) {
            while (rs.next()) {
                Kategori kat = new Kategori();
                kat.setIdKategori(rs.getInt("idkategori"));
                kat.setNama(rs.getString("nama"));
                kat.setKeterangan(rs.getString("keterangan"));
                list.add(kat);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public ArrayList<Kategori> search(String keyword) {
        ArrayList<Kategori> list = new ArrayList<>();
        String sql = "SELECT * FROM public.kategori "
                + "WHERE nama ILIKE ? OR keterangan ILIKE ? ORDER BY idkategori";

        try (var c = DBHelper.getConnection();
             var ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            try (var rs = ps.executeQuery()) {
                while (rs.next()) {
                    Kategori kat = new Kategori();
                    kat.setIdKategori(rs.getInt("idkategori"));
                    kat.setNama(rs.getString("nama"));
                    kat.setKeterangan(rs.getString("keterangan"));
                    list.add(kat);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void save() {
        if (getById(idKategori).getIdKategori() == 0) {
            String sql = "INSERT INTO public.kategori (nama, keterangan) VALUES (?, ?)";
            this.idKategori = DBHelper.insertQueryGetId(sql, nama, keterangan);
        } else {
            String sql = "UPDATE public.kategori SET nama = ?, keterangan = ? WHERE idkategori = ?";
            DBHelper.executeQuery(sql, nama, keterangan, idKategori);
        }
    }

    public void delete() {
        String sql = "DELETE FROM public.kategori WHERE idkategori = ?";
        DBHelper.executeQuery(sql, idKategori);
    }

    // Agar JComboBox menampilkan nama kategori
    @Override
    public String toString() {
        return nama;
    }
}
