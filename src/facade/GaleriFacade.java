package facade;

import entity.*;
import factory.EserTuru;
import service.*;

public class GaleriFacade implements IGaleriFacade {

    private final EserService eserService = new EserService();
    private final SergiService sergiService = new SergiService();
    private final SanatciService sanatciService = new SanatciService();
    private final SiparisService siparisService = new SiparisService();

    // =====================
    // ESER
    // =====================
    @Override
    public void eserEkle(EserTuru tur, int id, String isim, int yil, double fiyat, String durum, int sanatciId, Integer sergiId) {
        eserService.eserEkle(tur, id, isim, yil, fiyat, durum, sanatciId, sergiId);
    }

    @Override
    public void eserListele() {
        eserService.eserListele();
    }

    @Override
    public void eserSil(int id) {
        eserService.eserSil(id);
    }

    @Override
    public void fiyatGuncelle(int id, double fiyat) {
        eserService.fiyatGuncelle(id, fiyat);
    }

    // =====================
    // SERGİ
    // =====================
    @Override
    public void sergiEkle(Sergi sergi) {
        sergiService.sergiEkle(sergi);
    }

    @Override
    public void sergiListele() {
        sergiService.sergileriListele();
    }

    // =====================
    // SANATÇI
    // =====================
    @Override
    public void sanatciEkle(String isim, String email, String sifre, String telefon) {
        sanatciService.sanatciEkle(isim, email, sifre, telefon);
    }

    // =====================
    // 🔥 SATIŞ (BEHAVIORAL PATTERN)
    // =====================
    @Override
    public void siparisOlustur(Musteri musteri, Eser eser) {
        siparisService.siparisOlustur(musteri, eser);
    }
}