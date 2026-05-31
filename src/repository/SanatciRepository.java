package repository;

import database.DatabaseConnection;
import entity.Sanatci;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SanatciRepository {

    // Sanatçı Ekleme
    public void ekle(String isim, String email, String sifre, String telefon) {

        String sql = "INSERT INTO Sanatci (isim, email, sifre, telefon, rol) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, isim);
            ps.setString(2, email);
            ps.setString(3, sifre);
            ps.setString(4, telefon);
            ps.setString(5, "SANATCI");

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 🔥 EMAIL İLE BUL (LOGIN İÇİN KRİTİK)
    public Sanatci emailIleBul(String email) {

        String sql = "SELECT * FROM Sanatci WHERE email = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Sanatci(
                        rs.getInt("sanatci_id"),
                        rs.getString("isim"),
                        rs.getString("email"),
                        rs.getString("sifre"),
                        rs.getString("telefon"),
                        rs.getString("rol")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // 🔥 LISTELEME (ADMIN PANEL İÇİN)
    public List<Sanatci> listele() {

        List<Sanatci> liste = new ArrayList<>();

        String sql = "SELECT * FROM Sanatci";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Sanatci s = new Sanatci(
                        rs.getInt("sanatci_id"),
                        rs.getString("isim"),
                        rs.getString("email"),
                        rs.getString("sifre"),
                        rs.getString("telefon"),
                        rs.getString("rol")
                );

                liste.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }
}