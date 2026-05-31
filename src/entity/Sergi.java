package entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Sergi {

    private int sergiId;
    private String isim;
    private LocalDate baslangicTarihi;
    private LocalDate bitisTarihi;
    private int sanatciId;

    private List<Eser> eserler = new ArrayList<>();

    public Sergi(int sergiId, String isim,
                 LocalDate baslangicTarihi,
                 LocalDate bitisTarihi,
                 int sanatciId) {

        this.sergiId = sergiId;
        this.isim = isim;
        this.baslangicTarihi = baslangicTarihi;
        this.bitisTarihi = bitisTarihi;
        this.sanatciId = sanatciId;
    }

    public int getSergiId() {

        return sergiId;
    }

    public String getIsim() {
        return isim;
    }

    public LocalDate getBaslangicTarihi() {
        return baslangicTarihi;
    }

    public LocalDate getBitisTarihi() {
        return bitisTarihi;
    }

    public int getSanatciId() {
        return sanatciId;
    }

    public List<Eser> getEserler() {
        return eserler;
    }

    public void eserEkle(Eser eser) {
        this.eserler.add(eser);
    }
}