package controller;

import database.DatabaseConnection;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class LoginController {

    @GetMapping("/")
    public String girisEkrani() { return "index"; }

    @GetMapping("/kayit")
    public String kayitEkrani() { return "kayit"; }

    @PostMapping("/kayit")
    public String kayitYap(@RequestParam String isim, @RequestParam String email,
                           @RequestParam String sifre, @RequestParam String rol, Model model) {
        String query;
        if ("Sanatçı".equals(rol)) {
            query = "INSERT INTO Sanatci (isim, email, sifre, rol) VALUES (?, ?, ?, 'SANATCI')";
        } else {
            query = "INSERT INTO Musteri (isim, email, sifre, rol) VALUES (?, ?, ?, 'MUSTERI')";
        }
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, isim);
            stmt.setString(2, email);
            stmt.setString(3, sifre);
            stmt.executeUpdate();
            model.addAttribute("mesaj", "Kayıt başarılı! Şimdi giriş yapabilirsiniz.");
            return "index";
        } catch (SQLException e) {
            e.printStackTrace();
            model.addAttribute("mesaj", "Hata: Kayıt gerçekleştirilemedi! " + e.getMessage());
            return "kayit";
        }
    }

    @PostMapping("/login")
    public String loginKontrol(@RequestParam String email, @RequestParam String sifre,
                               @RequestParam String rol, HttpSession session, Model model) {
        if ("Yönetici".equals(rol)) {
            if ("admin@galeri.com".equals(email) && "admin123".equals(sifre)) {
                session.setAttribute("aktifKullanici", "Admin");
                session.setAttribute("rol", "Yönetici");
                return "redirect:/admin-dashboard";
            } else {
                model.addAttribute("mesaj", "Hatalı Yönetici Bilgisi!");
                return "index";
            }
        }
        String query = "Sanatçı".equals(rol) ?
                "SELECT sanatci_id as id, isim FROM Sanatci WHERE email = ? AND sifre = ?" :
                "SELECT musteri_id as id, isim FROM Musteri WHERE email = ? AND sifre = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, email);
            stmt.setString(2, sifre);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                session.setAttribute("kullaniciId", rs.getInt("id"));
                session.setAttribute("aktifKullanici", rs.getString("isim"));
                session.setAttribute("rol", rol);
                return "redirect:/" + ("Sanatçı".equals(rol) ? "sanatci-panel" : "musteri-panel");
            }
        } catch (SQLException e) { e.printStackTrace(); }
        model.addAttribute("mesaj", "Hatalı giriş bilgileri!");
        return "index";
    }

    @PostMapping("/eser-ekle")
    public String eserEkle(@RequestParam String isim,
                           @RequestParam double fiyat,
                           @RequestParam String resim_yolu,
                           @RequestParam("sergi_id") int sergiId,
                           HttpSession session) {
        Integer sanatciId = (Integer) session.getAttribute("kullaniciId");
        if (sanatciId == null) return "redirect:/";

        String query = "INSERT INTO Eser (isim, fiyat, durum, resim_yolu, sanatci_id, sergi_id) VALUES (?, ?, 'Satışta', ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, isim);
            stmt.setDouble(2, fiyat);
            stmt.setString(3, resim_yolu);
            stmt.setInt(4, sanatciId);
            stmt.setInt(5, sergiId); // Veritabanındaki eseri, sanatçının seçtiği sergiye bağlıyoruz!

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "redirect:/sanatci-panel";
    }

    @PostMapping("/sergi-ekle")
    public String sergiEkle(@RequestParam String isim, @RequestParam String baslangic_tarihi,
                            @RequestParam String bitis_tarihi, HttpSession session) {
        Integer sanatciId = (Integer) session.getAttribute("kullaniciId");
        if (sanatciId == null) return "redirect:/";
        String query = "INSERT INTO Sergi (isim, baslangic_tarihi, bitis_tarihi, sanatci_id) VALUES (?, CAST(? AS DATE), CAST(? AS DATE), ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, isim);
            stmt.setString(2, baslangic_tarihi);
            stmt.setString(3, bitis_tarihi);
            stmt.setInt(4, sanatciId);
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
        return "redirect:/sanatci-panel";
    }

    @GetMapping("/eser-satinal/{eserId}")
    public String eserSatinAl(@PathVariable int eserId, HttpSession session) {
        Integer musteriId = (Integer) session.getAttribute("kullaniciId");
        if (musteriId == null) return "redirect:/";
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            double fiyat = 0;
            String fiyatQuery = "SELECT fiyat FROM Eser WHERE eser_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(fiyatQuery)) {
                ps.setInt(1, eserId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) fiyat = rs.getDouble("fiyat");
            }
            int siparisId = -1;
            String siparisQuery = "INSERT INTO Siparis (musteri_id, toplam_tutar) VALUES (?, ?) RETURNING siparis_id";
            try (PreparedStatement ps = conn.prepareStatement(siparisQuery)) {
                ps.setInt(1, musteriId);
                ps.setDouble(2, fiyat);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) siparisId = rs.getInt("siparis_id");
            }
            String detayQuery = "INSERT INTO Siparis_Detay (siparis_id, eser_id, satis_fiyati) VALUES (?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(detayQuery)) {
                ps.setInt(1, siparisId);
                ps.setInt(2, eserId);
                ps.setDouble(3, fiyat);
                ps.executeUpdate();
            }
            String updateEserQuery = "UPDATE Eser SET durum = 'SATILDI / Kargoda' WHERE eser_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(updateEserQuery)) {
                ps.setInt(1, eserId);
                ps.executeUpdate();
            }
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            e.printStackTrace();
        } finally {
            if (conn != null) try { conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        return "redirect:/musteri-panel";
    }

    @GetMapping("/musteri-panel")
    public String musteriPanel(HttpSession session, Model model) {
        Integer musteriId = (Integer) session.getAttribute("kullaniciId");
        if (musteriId == null) return "redirect:/";

        List<Map<String, Object>> hamSergiler = tabloyuGetir("SELECT sergi_id, isim, baslangic_tarihi, bitis_tarihi FROM Sergi ORDER BY sergi_id DESC");
        List<Map<String, Object>> temizSergiler = new ArrayList<>();
        for (Map<String, Object> s : hamSergiler) {
            Map<String, Object> yeniS = new HashMap<>();
            Object idObj = s.get("sergi_id") != null ? s.get("sergi_id") : s.get("sergi_id".toUpperCase());
            yeniS.put("id", String.valueOf(idObj));
            yeniS.put("isim", s.get("isim") != null ? s.get("isim") : s.get("ISIM"));
            yeniS.put("baslangic_tarihi", s.get("baslangic_tarihi") != null ? s.get("baslangic_tarihi") : s.get("BASLANGIC_TARIHI"));
            yeniS.put("bitis_tarihi", s.get("bitis_tarihi") != null ? s.get("bitis_tarihi") : s.get("BITIS_TARIHI"));
            temizSergiler.add(yeniS);
        }

        List<Map<String, Object>> hamEserler = tabloyuGetir("SELECT eser_id, isim, fiyat, durum, resim_yolu, sergi_id FROM Eser ORDER BY eser_id DESC");
        List<Map<String, Object>> temizEserler = new ArrayList<>();
        for (Map<String, Object> e : hamEserler) {
            Map<String, Object> yeniE = new HashMap<>();
            yeniE.put("eser_id", e.get("eser_id") != null ? e.get("eser_id") : e.get("ESER_ID"));
            yeniE.put("isim", e.get("isim") != null ? e.get("isim") : e.get("ISIM"));
            yeniE.put("fiyat", e.get("fiyat") != null ? e.get("fiyat") : e.get("FIYAT"));
            yeniE.put("durum", e.get("durum") != null ? e.get("durum") : e.get("DURUM"));
            yeniE.put("resim_yolu", e.get("resim_yolu") != null ? e.get("resim_yolu") : e.get("RESIM_YOLU"));

            Object sIdObj = e.get("sergi_id") != null ? e.get("sergi_id") : e.get("sergi_id".toUpperCase());
            yeniE.put("sergiId", sIdObj != null ? String.valueOf(sIdObj) : "YOK");

            temizEserler.add(yeniE);
        }

        model.addAttribute("sergiler", temizSergiler);
        model.addAttribute("eserler", temizEserler);

        String alinanlarQuery = "SELECT e.eser_id, e.isim, e.fiyat, e.durum, e.resim_yolu FROM Eser e " +
                "JOIN Siparis_Detay sd ON e.eser_id = sd.eser_id " +
                "JOIN Siparis s ON sd.siparis_id = s.siparis_id " +
                "WHERE s.musteri_id = " + musteriId;
        model.addAttribute("alinanEserler", tabloyuGetir(alinanlarQuery));
        return "musteri-panel";
    }

    @GetMapping("/sergi-detay/{sergiId}")
    public String sergiDetay(@PathVariable("sergiId") int sergiId,
                             HttpSession session,
                             Model model) {

        if (session.getAttribute("kullaniciId") == null)
            return "redirect:/";

        List<Map<String, Object>> sergiList =
                tabloyuGetir("SELECT * FROM Sergi WHERE sergi_id = " + sergiId);

        if (sergiList.isEmpty())
            return "redirect:/musteri-panel";

        model.addAttribute("sergi", sergiList.get(0));

        String sql =
                "SELECT eser_id, isim, fiyat, durum, resim_yolu, sergi_id " +
                        "FROM Eser WHERE sergi_id = " + sergiId;

        model.addAttribute("eserler", tabloyuGetir(sql));

        return "sergi-detay";
    }

    @GetMapping("/sanatci-panel")
    public String sanatciPanel(HttpSession session, Model model) {
        Integer sanatciId = (Integer) session.getAttribute("kullaniciId");
        if (sanatciId == null) return "redirect:/";

        model.addAttribute("sergiler", tabloyuGetir("SELECT sergi_id, isim FROM Sergi WHERE sanatci_id = " + sanatciId));

        model.addAttribute("eserler", tabloyuGetir("SELECT * FROM Eser WHERE sanatci_id = " + sanatciId + " ORDER BY eser_id DESC"));

        String satilanlarQuery = "SELECT e.isim as eser_isim, e.resim_yolu, e.fiyat, e.durum, m.isim as musteri_isim " +
                "FROM Eser e " +
                "JOIN Siparis_Detay sd ON e.eser_id = sd.eser_id " +
                "JOIN Siparis s ON sd.siparis_id = s.siparis_id " +
                "JOIN Musteri m ON s.musteri_id = m.musteri_id " +
                "WHERE e.sanatci_id = " + sanatciId;
        model.addAttribute("satilanEserler", tabloyuGetir(satilanlarQuery));

        return "sanatci-panel";
    }

    @GetMapping("/admin-dashboard")
    public String adminDashboard(Model model) {
        List<Map<String, Object>> sanatcilar = tabloyuGetir("SELECT sanatci_id, isim, email FROM Sanatci");
        List<Map<String, Object>> musteriler = tabloyuGetir("SELECT musteri_id, isim, email FROM Musteri");
        List<Map<String, Object>> eserler = tabloyuGetir("SELECT * FROM Eser");
        List<Map<String, Object>> sergiler = tabloyuGetir("SELECT * FROM Sergi");

        String satisQuery = "SELECT e.isim as eser_adi, e.fiyat, m.isim as musteri_adi, s.tarih " +
                "FROM Eser e " +
                "JOIN Siparis_Detay sd ON e.eser_id = sd.eser_id " +
                "JOIN Siparis s ON sd.siparis_id = s.siparis_id " +
                "JOIN Musteri m ON s.musteri_id = m.musteri_id";
        List<Map<String, Object>> satislar = tabloyuGetir(satisQuery);

        // Toplam Ciro Hesaplama
        double toplamCiro = 0;
        for (Map<String, Object> satis : satislar) {
            toplamCiro += ((Number) satis.get("fiyat")).doubleValue();
        }

        model.addAttribute("sanatcilar", sanatcilar);
        model.addAttribute("musteriler", musteriler);
        model.addAttribute("eserler", eserler);
        model.addAttribute("sergiler", sergiler);
        model.addAttribute("satislar", satislar);

        model.addAttribute("toplamSanatci", sanatcilar.size());
        model.addAttribute("toplamMusteri", musteriler.size());
        model.addAttribute("toplamEser", eserler.size());
        model.addAttribute("toplamSergi", sergiler.size());
        model.addAttribute("toplamCiro", toplamCiro);

        return "admin-dashboard";
    }

    @GetMapping("/cikis")
    public String cikisYap(HttpSession session) { session.invalidate(); return "redirect:/"; }

    private List<Map<String, Object>> tabloyuGetir(String sql) {
        List<Map<String, Object>> liste = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            ResultSetMetaData meta = rs.getMetaData();
            int cols = meta.getColumnCount();
            while (rs.next()) {
                Map<String, Object> satir = new HashMap<>();
                for (int i = 1; i <= cols; i++) {
                    satir.put(meta.getColumnName(i).toLowerCase(), rs.getObject(i));
                }
                liste.add(satir);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return liste;
    }
}