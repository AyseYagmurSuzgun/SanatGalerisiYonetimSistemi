package entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Siparis {

    private int siparisId;
    private Musteri musteri;
    private Date tarih;
    private double toplamTutar;

    private List<SiparisDetay> detaylar = new ArrayList<>();

    public int getSiparisId() {
        return siparisId;
    }

    public void setSiparisId(int siparisId) {
        this.siparisId = siparisId;
    }

    public Musteri getMusteri() {
        return musteri;
    }

    public void setMusteri(Musteri musteri) {
        this.musteri = musteri;
    }

    public Date getTarih() {
        return tarih;
    }

    public void setTarih(Date tarih) {
        this.tarih = tarih;
    }

    public double getToplamTutar() {
        return toplamTutar;
    }

    public void setToplamTutar(double toplamTutar) {
        this.toplamTutar = toplamTutar;
    }

    public List<SiparisDetay> getDetaylar() {
        return detaylar;
    }

    public void setDetaylar(List<SiparisDetay> detaylar) {
        this.detaylar = detaylar;
    }

    public void toplamHesapla() {
        double toplam = 0;
        for (SiparisDetay d : detaylar) {
            toplam += d.getSatisFiyati();
        }
        this.toplamTutar = toplam;
    }
}