package repository;

import database.DatabaseConnection;
import entity.Sergi;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SergiRepository {

    // Sergi Ekleme
    public void ekle(Sergi sergi) {

        String sql = "INSERT INTO Sergi (isim, baslangic_tarihi, bitis_tarihi, sanatci_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sergi.getIsim());

            ps.setDate(2, Date.valueOf(sergi.getBaslangicTarihi()));

            if (sergi.getBitisTarihi() != null)
                ps.setDate(3, Date.valueOf(sergi.getBitisTarihi()));
            else
                ps.setNull(3, Types.DATE);

            ps.setInt(4, sergi.getSanatciId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Sergi Listeleme
    public List<Sergi> listele() {

        List<Sergi> liste = new ArrayList<>();

        String sql = "SELECT * FROM Sergi";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Sergi s = new Sergi(
                        rs.getInt("sergi_id"),
                        rs.getString("isim"),
                        rs.getDate("baslangic_tarihi").toLocalDate(),
                        rs.getDate("bitis_tarihi") != null
                                ? rs.getDate("bitis_tarihi").toLocalDate()
                                : null,
                        rs.getInt("sanatci_id")
                );

                liste.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    // 🔥 TEK SERGİ GETİR (SERVICE İÇİN KRİTİK)
    public Sergi bul(int sergiId) {

        String sql = "SELECT * FROM Sergi WHERE sergi_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, sergiId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Sergi(
                        rs.getInt("sergi_id"),
                        rs.getString("isim"),
                        rs.getDate("baslangic_tarihi").toLocalDate(),
                        rs.getDate("bitis_tarihi") != null
                                ? rs.getDate("bitis_tarihi").toLocalDate()
                                : null,
                        rs.getInt("sanatci_id")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // 🔥 SİLME
    public void sil(int sergiId) {

        String sql = "DELETE FROM Sergi WHERE sergi_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, sergiId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 🔥 GÜNCELLEME
    public void guncelle(Sergi sergi) {

        String sql = "UPDATE Sergi SET isim=?, baslangic_tarihi=?, bitis_tarihi=?, sanatci_id=? WHERE sergi_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sergi.getIsim());
            ps.setDate(2, Date.valueOf(sergi.getBaslangicTarihi()));

            if (sergi.getBitisTarihi() != null)
                ps.setDate(3, Date.valueOf(sergi.getBitisTarihi()));
            else
                ps.setNull(3, Types.DATE);

            ps.setInt(4, sergi.getSanatciId());
            ps.setInt(5, sergi.getSergiId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}