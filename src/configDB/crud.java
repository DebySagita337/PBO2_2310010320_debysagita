/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configDB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Driver;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

/**
 *
 * @author ASUS
 */
public class crud {
   private final String namaDB = "db_potensi_tuna_makassar"; 
    private final String url = "jdbc:mysql://localhost:3306/" + namaDB;
    private final String username = "root"; // Sesuaikan jika berbeda
    private final String password = ""; // Sesuaikan jika berbeda
    private Connection koneksi;
    
    public crud() {
    try {
            // Memuat driver MySQL, sesuaikan jika menggunakan versi driver yang berbeda
            Class.forName("com.mysql.cj.jdbc.Driver");
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil dikoneksikan ke database: " + namaDB); 
        } catch (ClassNotFoundException | SQLException error) {
            JOptionPane.showMessageDialog(null, "Koneksi Gagal: " + error.getMessage());
        }
    }
    
    // =============================
    // Method Umum: Ambil Data (Baca)
    // =============================
    
    // Mengambil data untuk diisikan ke JTable
    public ResultSet getData(String query) {
        try {
            Statement stmt = koneksi.createStatement();
            return stmt.executeQuery(query);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error mengambil data: " + e.getMessage());
            return null;
        }
    }
    
    // =============================
    // 1. CRUD: user
    // =============================

    public void simpanUser(String id, String user, String passHash, String namaLengkap, String level) {
        String sql = "INSERT INTO user (id_user, username, password_hash, nama_lengkap, level_user) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, id);
            perintah.setString(2, user);
            perintah.setString(3, passHash);
            perintah.setString(4, namaLengkap);
            perintah.setString(5, level);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data User berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Simpan Data User: " + e.getMessage());
        }
    }
    
    public void ubahUser(String id, String user, String passHash, String namaLengkap, String level) {
        String sql = "UPDATE user SET username=?, password_hash=?, nama_lengkap=?, level_user=? WHERE id_user=?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, user);
            perintah.setString(2, passHash);
            perintah.setString(3, namaLengkap);
            perintah.setString(4, level);
            perintah.setString(5, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data User berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Ubah Data User: " + e.getMessage());
        }
    }
    
    public void hapusUser(String id) {
        try {
            String sql = "DELETE FROM user WHERE id_user = '" + id + "'";
            Statement st = koneksi.createStatement();
            st.executeUpdate(sql);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
        }
    }

    // =============================
    // 2. CRUD: ikan_tuna
    // =============================

    public void simpanIkanTuna(String id, String ilmiah, String lokal, String kingdom, String phylum, int panjang) {
        String sql = "INSERT INTO ikan_tuna (id_tuna, nama_ilmiah, nama_lokal, kingdom, phylum, max_panjang_cm) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, id);
            perintah.setString(2, ilmiah);
            perintah.setString(3, lokal);
            perintah.setString(4, kingdom);
            perintah.setString(5, phylum);
            perintah.setInt(6, panjang);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Ikan Tuna berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Simpan Data Ikan Tuna: " + e.getMessage());
        }
    }
    
    public void ubahIkanTuna(String id, String ilmiah, String lokal, String kingdom, String phylum, int panjang) {
        String sql = "UPDATE ikan_tuna SET nama_ilmiah=?, nama_lokal=?, kingdom=?, phylum=?, max_panjang_cm=? WHERE id_tuna=?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, ilmiah);
            perintah.setString(2, lokal);
            perintah.setString(3, kingdom);
            perintah.setString(4, phylum);
            perintah.setInt(5, panjang);
            perintah.setString(6, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Ikan Tuna berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Ubah Data Ikan Tuna: " + e.getMessage());
        }
    }
    
    public void hapusIkanTuna(String id) {
        String sql = "DELETE FROM ikan_tuna WHERE id_tuna = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Ikan Tuna berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Hapus Data Ikan Tuna: " + e.getMessage());
        }
    }

    // =============================
    // 3. CRUD: parameter_oseanografi
    // =============================

    public void simpanParameter(String id, String nama, String satuan, String keterangan) {
        String sql = "INSERT INTO parameter_oseanografi (id_parameter, nama_parameter, satuan, keterangan) VALUES (?, ?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, id);
            perintah.setString(2, nama);
            perintah.setString(3, satuan);
            perintah.setString(4, keterangan);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Parameter berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Simpan Data Parameter: " + e.getMessage());
        }
    }
    
    public void ubahParameter(String id, String nama, String satuan, String keterangan) {
        String sql = "UPDATE parameter_oseanografi SET nama_parameter=?, satuan=?, keterangan=? WHERE id_parameter=?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, nama);
            perintah.setString(2, satuan);
            perintah.setString(3, keterangan);
            perintah.setString(4, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Parameter berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Ubah Data Parameter: " + e.getMessage());
        }
    }

    public void hapusParameter(String id) {
        String sql = "DELETE FROM parameter_oseanografi WHERE id_parameter = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Parameter berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Hapus Data Parameter: " + e.getMessage());
        }
    }

    // =============================
    // 4. CRUD: alat_tangkap
    // =============================

    public void simpanAlatTangkap(String id, String jenis, String deskripsi) {
        String sql = "INSERT INTO alat_tangkap (id_alat_tangkap, jenis_alat, deskripsi) VALUES (?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, id);
            perintah.setString(2, jenis);
            perintah.setString(3, deskripsi);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Alat Tangkap berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Simpan Data Alat Tangkap: " + e.getMessage());
        }
    }

    public void ubahAlatTangkap(String id, String jenis, String deskripsi) {
        String sql = "UPDATE alat_tangkap SET jenis_alat=?, deskripsi=? WHERE id_alat_tangkap=?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, jenis);
            perintah.setString(2, deskripsi);
            perintah.setString(3, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Alat Tangkap berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Ubah Data Alat Tangkap: " + e.getMessage());
        }
    }

    public void hapusAlatTangkap(String id) {
        String sql = "DELETE FROM alat_tangkap WHERE id_alat_tangkap = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, id);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Alat Tangkap berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Hapus Data Alat Tangkap: " + e.getMessage());
        }
    }
    
    // =============================
    // 5. CRUD: data_penangkapan
    // =============================

    // ID Tangkapan adalah AUTO_INCREMENT, jadi tidak perlu diinput saat simpan
    public void simpanDataPenangkapan(String tanggal, String bulan, double hasil, String idAlat) {
        String sql = "INSERT INTO data_penangkapan (tanggal, bulan_penelitian, hasil_tangkapan_kg, id_alat_tangkap) VALUES (?, ?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, tanggal); 
            perintah.setString(2, bulan);
            perintah.setDouble(3, hasil);
            perintah.setString(4, idAlat);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Penangkapan berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Simpan Data Penangkapan: " + e.getMessage());
        }
    }

    public void ubahDataPenangkapan(int idTangkapan, String tanggal, String bulan, double hasil, String idAlat) {
        String sql = "UPDATE data_penangkapan SET tanggal=?, bulan_penelitian=?, hasil_tangkapan_kg=?, id_alat_tangkap=? WHERE id_tangkapan=?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, tanggal);
            perintah.setString(2, bulan);
            perintah.setDouble(3, hasil);
            perintah.setString(4, idAlat);
            perintah.setInt(5, idTangkapan);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Penangkapan berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Ubah Data Penangkapan: " + e.getMessage());
        }
    }

    public void hapusDataPenangkapan(int idTangkapan) {
        String sql = "DELETE FROM data_penangkapan WHERE id_tangkapan = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, idTangkapan);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Penangkapan berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Hapus Data Penangkapan: " + e.getMessage());
        }
    }

    // =============================
    // 6. CRUD: lokasi_zona_optimum
    // =============================

    // ID Lokasi adalah AUTO_INCREMENT, jadi tidak perlu diinput saat simpan
    public void simpanLokasi(String bulan, String lintang, String bujur, String keterangan) {
        String sql = "INSERT INTO lokasi_zona_optimum (bulan, lintang_s, bujur_t, keterangan) VALUES (?, ?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, bulan);
            perintah.setString(2, lintang);
            perintah.setString(3, bujur);
            perintah.setString(4, keterangan);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Lokasi Optimum berhasil disimpan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Simpan Data Lokasi Optimum: " + e.getMessage());
        }
    }

    public void ubahLokasi(int idLokasi, String bulan, String lintang, String bujur, String keterangan) {
        String sql = "UPDATE lokasi_zona_optimum SET bulan=?, lintang_s=?, bujur_t=?, keterangan=? WHERE id_lokasi=?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, bulan);
            perintah.setString(2, lintang);
            perintah.setString(3, bujur);
            perintah.setString(4, keterangan);
            perintah.setInt(5, idLokasi);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Lokasi Optimum berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Ubah Data Lokasi Optimum: " + e.getMessage());
        }
    }

    public void hapusLokasi(int idLokasi) {
        String sql = "DELETE FROM lokasi_zona_optimum WHERE id_lokasi = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, idLokasi);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Lokasi Optimum berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal Hapus Data Lokasi Optimum: " + e.getMessage());
        }
    }
}
