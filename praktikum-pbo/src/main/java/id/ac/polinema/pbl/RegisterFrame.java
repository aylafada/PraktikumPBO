
package id.ac.polinema.pbl;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class RegisterFrame extends JFrame {

    private JTextField txtUsername;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JPasswordField txtKonfirmasiPassword;

    public RegisterFrame() {
        setSize(400, 650);
        setTitle("Buat Akun Baru");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        // Judul
        JLabel lblJudul = new JLabel("Buat Akun Baru", SwingConstants.CENTER);
        lblJudul.setBounds(40, 20, 300, 30);
        add(lblJudul);

        // Deskripsi
        JLabel lblDeskripsi = new JLabel(
                "<html><center>Daftar untuk menikmati layanan Brawijaya Street Food.</center></html>",
                SwingConstants.CENTER);
        lblDeskripsi.setBounds(30, 55, 320, 40);
        add(lblDeskripsi);

        // Username
        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(40, 110, 300, 25);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(40, 135, 300, 35);
        add(txtUsername);

        JLabel lblInfoUsername = new JLabel(
                "3-30 karakter: huruf, angka, titik, atau garis bawah.");
        lblInfoUsername.setBounds(40, 172, 320, 25);
        add(lblInfoUsername);

        // Email
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(40, 210, 300, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(40, 235, 300, 35);
        add(txtEmail);

        // Password
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(40, 285, 300, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(40, 310, 300, 35);
        add(txtPassword);

        JLabel lblInfoPassword = new JLabel("Minimal 8 karakter");
        lblInfoPassword.setBounds(40, 347, 300, 25);
        add(lblInfoPassword);

        // Konfirmasi Password
        JLabel lblKonfirmasi = new JLabel("Konfirmasi Password");
        lblKonfirmasi.setBounds(40, 385, 300, 25);
        add(lblKonfirmasi);

        txtKonfirmasiPassword = new JPasswordField();
        txtKonfirmasiPassword.setBounds(40, 410, 300, 35);
        add(txtKonfirmasiPassword);

        // Tombol Daftar
        JButton btnDaftar = new JButton("Daftar Sekarang");
        btnDaftar.setBounds(40, 465, 300, 40);

        btnDaftar.addActionListener(e -> {

            String username = txtUsername.getText().trim();
            String email = txtEmail.getText().trim();
            String password = new String(txtPassword.getPassword());
            String konfirmasi = new String(txtKonfirmasiPassword.getPassword());

            if (username.isEmpty() || email.isEmpty()
                    || password.isEmpty() || konfirmasi.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Semua data harus diisi!");

            } else if (username.length() < 3 || username.length() > 30) {

                JOptionPane.showMessageDialog(this,
                        "Username harus 3-30 karakter!");

            } else if (!username.matches("[a-zA-Z0-9._]+")) {

                JOptionPane.showMessageDialog(this,
                        "Username hanya boleh menggunakan huruf, angka, titik, dan garis bawah!");

            } else if (!email.contains("@") || !email.contains(".")) {

                JOptionPane.showMessageDialog(this,
                        "Format email tidak valid!");

            } else if (password.length() < 8) {

                JOptionPane.showMessageDialog(this,
                        "Password minimal 8 karakter!");

            } else if (!password.equals(konfirmasi)) {

                JOptionPane.showMessageDialog(this,
                        "Konfirmasi password tidak sesuai!");

            } else if (DataAkun.cekUsername(username)) {

                JOptionPane.showMessageDialog(this,
                        "Username sudah digunakan!");

            } else if (DataAkun.cekEmail(email)) {

                JOptionPane.showMessageDialog(this,
                        "Email sudah digunakan!");

            } else {

                DataAkun.tambahAkun(username, email, password);

                JOptionPane.showMessageDialog(this,
                        "Pendaftaran berhasil! Silakan login.");

                dispose();
            }
        });

        add(btnDaftar);

        // Tulisan atau
        JLabel lblAtau = new JLabel("atau", SwingConstants.CENTER);
        lblAtau.setBounds(40, 515, 300, 25);
        add(lblAtau);

        // Tombol Tamu
        JButton btnTamu = new JButton("Lihat Menu sebagai Tamu");
        btnTamu.setBounds(40, 545, 300, 35);

        btnTamu.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Masuk sebagai Tamu");
        });

        add(btnTamu);

        // Kembali ke Login
        JLabel lblLogin = new JLabel("Sudah memiliki akun?");
        lblLogin.setBounds(55, 590, 145, 25);
        add(lblLogin);

        JButton btnLogin = new JButton("Masuk di sini");
        btnLogin.setBounds(195, 590, 145, 25);

        btnLogin.addActionListener(e -> {
            dispose();
        });

        add(btnLogin);
    }
}
