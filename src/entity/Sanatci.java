package entity;

public class Sanatci {

    private int sanatciId;
    private String isim;
    private String email;
    private String sifre;
    private String telefon;
    private String rol;

    public Sanatci(int sanatciId, String isim, String email,
                   String sifre, String telefon, String rol) {
        this.sanatciId = sanatciId;
        this.isim = isim;
        this.email = email;
        this.sifre = sifre;
        this.telefon = telefon;
        this.rol = rol;
    }

    public int getSanatciId() {
        return sanatciId;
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

    public String getTelefon() {
        return telefon;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}