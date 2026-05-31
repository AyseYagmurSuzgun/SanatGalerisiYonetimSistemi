package entity;

public class SiparisDetay {

    private int detayId;
    private Eser eser;
    private double satisFiyati;

    public int getDetayId() {
        return detayId;
    }

    public void setDetayId(int detayId) {
        this.detayId = detayId;
    }

    public Eser getEser() {
        return eser;
    }

    public void setEser(Eser eser) {
        this.eser = eser;
    }

    public double getSatisFiyati() {
        return satisFiyati;
    }

    public void setSatisFiyati(double satisFiyati) {
        this.satisFiyati = satisFiyati;
    }
}