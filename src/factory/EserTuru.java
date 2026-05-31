package factory;

public enum EserTuru {

    TABLO("Tablo"),
    SERAMIK("Seramik"),
    FOTOGRAF("Fotoğraf");

    private final String ad;

    EserTuru(String ad) {
        this.ad = ad;
    }

    public String getAd() {
        return ad;
    }
}