package entity;

import state.EserDurumu;
import state.SergideState;
import state.SatildiState;

public abstract class Eser {

    private int eserId;
    private String isim;
    private int yil;
    private double fiyat;
    private EserDurumu durum;
    private String resimYolu;

    public Eser(int eserId, String isim, int yil, double fiyat, String resimYolu) {
        this.eserId = eserId;
        this.isim = isim;
        this.yil = yil;
        setFiyat(fiyat);
        this.resimYolu = resimYolu;

        this.durum = new SergideState();
    }

    public void durumGoster() {
        durum.durumGoster();
    }

    public String getDurumAdi() {
        return durum.getDurumAdi();
    }

    public void sergiyeAl() {
        this.durum = new SergideState();
    }

    public void sat() {
        if (durum instanceof SatildiState) {
            throw new IllegalStateException("Eser zaten satılmış!");
        }
        this.durum = new SatildiState();
    }

    public int getEserId() {
        return eserId;
    }

    public String getIsim() {
        return isim;
    }

    public int getYil() {
        return yil;
    }

    public double getFiyat() {
        return fiyat;
    }

    public String getResimYolu() {
        return resimYolu;
    }

    public EserDurumu getDurum() {
        return durum;
    }

    public void setResimYolu(String resimYolu) {
        this.resimYolu = resimYolu;
    }

    public void setFiyat(double fiyat) {
        if (fiyat < 0) {
            throw new IllegalArgumentException("Fiyat negatif olamaz");
        }
        this.fiyat = fiyat;
    }

    public abstract void bilgileriGoster();
}