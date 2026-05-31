package entity;

public class Musteri {

    private int musteriId;
    private String isim;
    private String email;
    private String sifre;
    private int yas;
    private String cinsiyet;
    private String telefon;
    private String rol;

    public Musteri(int musteriId, String isim, String email, String sifre,
                   int yas, String cinsiyet, String telefon, String rol) {
        this.musteriId = musteriId;
        this.isim = isim;
        this.email = email;
        this.sifre = sifre;
        this.yas = yas;
        this.cinsiyet = cinsiyet;
        this.telefon = telefon;
        this.rol = rol;
    }

    public int getMusteriId() {
        return musteriId;
    }

    public String getIsim() {
        return isim;
    }

    public String getEmail() {
        return email;
    }

    public String getSifre() {
        return sifre;
    }

    public int getYas() {
        return yas;
    }

    public String getCinsiyet() {
        return cinsiyet;
    }

    public String getTelefon() {
        return telefon;
    }

    public String getRol() {
        return rol;
    }
}