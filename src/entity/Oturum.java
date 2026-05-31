package entity;

public class Oturum {

    private static Oturum instance;
    private Sanatci aktifSanatci;
    private Musteri aktifMusteri;
    private boolean aktifAdmin = false;

    private Oturum() {}

    public static synchronized Oturum getInstance() {
        if (instance == null) {
            instance = new Oturum();
        }
        return instance;
    }

    public Sanatci getAktifSanatci() {
        return aktifSanatci;
    }

    public void setAktifSanatci(Sanatci aktifSanatci) {
        this.aktifSanatci = aktifSanatci;
        this.aktifMusteri = null;
        this.aktifAdmin = false;
    }

    public Musteri getAktifMusteri() {
        return aktifMusteri;
    }

    public void setAktifMusteri(Musteri aktifMusteri) {
        this.aktifMusteri = aktifMusteri;
        this.aktifSanatci = null;
        this.aktifAdmin = false;
    }

    public boolean isAktifAdmin() {
        return aktifAdmin;
    }

    public void setAktifAdmin(boolean aktifAdmin) {
        this.aktifAdmin = aktifAdmin;
        this.aktifSanatci = null;
        this.aktifMusteri = null;
    }

    public void cikisYap() {
        this.aktifSanatci = null;
        this.aktifMusteri = null;
        this.aktifAdmin = false;
    }
}