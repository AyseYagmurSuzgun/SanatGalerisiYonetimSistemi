package repository;

import database.DatabaseConnection;
import entity.Siparis;
import entity.SiparisDetay;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SiparisRepository {

    // 🔥 SIPARİŞ + DETAY KAYDET (EN KRİTİK METHOD)
    public void kaydet(Siparis siparis) {

        String siparisSql =
                "INSERT INTO Siparis (musteri_id, tarih, toplam_tutar) VALUES (?, ?, ?)";

        String detaySql =
                "INSERT INTO Siparis_Detay (siparis_id, eser_id, satis_fiyati) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false); // 🔥 transaction

            // 1. Sipariş ekle
            PreparedStatement psSiparis =
                    conn.prepareStatement(siparisSql, Statement.RETURN_GENERATED_KEYS);

            psSiparis.setInt(1, siparis.getMusteri().getMusteriId());
            psSiparis.setDate(2, new java.sql.Date(siparis.getTarih().getTime()));
            psSiparis.setDouble(3, siparis.getToplamTutar());

            psSiparis.executeUpdate();

            // siparis id al
            ResultSet rs = psSiparis.getGeneratedKeys();

            int siparisId = 0;
            if (rs.next()) {
                siparisId = rs.getInt(1);
            }

            // 2. Sipariş detaylarını ekle
            PreparedStatement psDetay =
                    conn.prepareStatement(detaySql);

            for (SiparisDetay detay : siparis.getDetaylar()) {

                psDetay.setInt(1, siparisId);
                psDetay.setInt(2, detay.getEser().getEserId());
                psDetay.setDouble(3, detay.getSatisFiyati());

                psDetay.addBatch();
            }

            psDetay.executeBatch();

            conn.commit(); // 🔥 başarı

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 🔥 SIPARİŞ LİSTELEME
    public List<Siparis> listele() {

        List<Siparis> liste = new ArrayList<>();

        String sql = "SELECT * FROM Siparis";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Siparis s = new Siparis();

                s.setSiparisId(rs.getInt("siparis_id"));
                s.setToplamTutar(rs.getDouble("toplam_tutar"));
                s.setTarih(rs.getDate("tarih"));

                liste.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    // 🔥 TEK SİPARİŞ DETAY GETİR (opsiyonel ama iyi puan)
    public List<SiparisDetay> detaylariGetir(int siparisId) {

        List<SiparisDetay> liste = new ArrayList<>();

        String sql = "SELECT * FROM Siparis_Detay WHERE siparis_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, siparisId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                SiparisDetay d = new SiparisDetay();

                d.setSatisFiyati(rs.getDouble("satis_fiyati"));

                liste.add(d);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }
}