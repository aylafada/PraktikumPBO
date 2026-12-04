
package id.ac.polinema.frontend;

import id.ac.polinema.backend.DBHelper;

public class TestKoneksi {
    public static void main(String[] args) {
        try {
            DBHelper.getConnection();
            System.out.println("Koneksi database berhasil!");
        } catch (Exception e) {
            System.out.println("Koneksi database gagal!");
            e.printStackTrace();
        }
    }
}
