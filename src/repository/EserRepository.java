package repository;

import database.DatabaseConnection;
import entity.*;
import factory.EserFactory;
import factory.EserTuru;
import state.SatildiState;
import state.SergideState;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EserRepository {

    // Eser Ekleme
    public void kaydet(Eser eser, String tur, int sanatciId, Integer sergiId) {

        String sql = "INSERT INTO Eser (isim, yil, fiyat, durum, tur, sanatci_id, sergi_id) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, eser.getIsim());
            ps.setInt(2, eser.getYil());
            ps.setDouble(3, eser.getFiyat());

            // STATE → DB STRING
            ps.setString(4, eser.getDurum().getDurumAdi());

            ps.setString(5, tur);
            ps.setInt(6, sanatciId);

            if (sergiId == null)
                ps.setNull(7, Types.INTEGER);
            else
                ps.setInt(7, sergiId);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 🔥 FIXED: listele (ARTIK ENTITY DÖNÜYOR)
    public List<Eser> listele() {

        List<Eser> liste = new ArrayList<>();

        String sql = "SELECT * FROM Eser";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                int id = rs.getInt("eser_id");
                String isim = rs.getString("isim");
                int yil = rs.getInt("yil");
                double fiyat = rs.getDouble("fiyat");
                String durum = rs.getString("durum");
                String resim = rs.getString("resim_yolu");

                String tur = rs.getString("tur");

                Eser eser = EserFactory.eserOlustur(
                        EserTuru.valueOf(tur),
                        id,
                        isim,
                        yil,
                        fiyat,
                        durum,
                        resim
                );

                // STATE MAPPING
                if (durum.equals("SATILDI")) {
                    eser.sat();
                } else {
                    eser.sat();
                }

                liste.add(eser);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    // Fiyat Güncelleme
    public void fiyatGuncelle(int eserId, double yeniFiyat) {

        String sql = "UPDATE Eser SET fiyat = ? WHERE eser_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, yeniFiyat);
            ps.setInt(2, eserId);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 🔥 SATIŞ İÇİN KRİTİK METHOD
    public void durumGuncelle(int eserId, String durum) {

        String sql = "UPDATE Eser SET durum = ? WHERE eser_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, durum);
            ps.setInt(2, eserId);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Eser Silme
    public void sil(int eserId) {

        String sql = "DELETE FROM Eser WHERE eser_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, eserId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 🔥 TEK ESER GETİR (SİPARİŞ İÇİN ÇOK ÖNEMLİ)
    public Eser bul(int eserId) {

        String sql = "SELECT * FROM Eser WHERE eser_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, eserId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String tur = rs.getString("tur");

                return EserFactory.eserOlustur(
                        EserTuru.valueOf(tur),
                        rs.getInt("eser_id"),
                        rs.getString("isim"),
                        rs.getInt("yil"),
                        rs.getDouble("fiyat"),
                        rs.getString("durum"),
                        rs.getString("resim_yolu")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public void sergiGuncelle(int eserId, int sergiId) {

        String sql = "UPDATE Eser SET sergi_id = ? WHERE eser_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, sergiId);
            ps.setInt(2, eserId);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}