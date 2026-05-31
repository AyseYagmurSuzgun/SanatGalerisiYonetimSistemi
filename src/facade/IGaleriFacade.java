package facade;

import entity.*;
import factory.EserTuru;

public interface IGaleriFacade {

    // =====================
    // ESER
    // =====================
    void eserEkle(EserTuru tur, int id, String isim, int yil, double fiyat,
                  String durum, int sanatciId, Integer sergiId);

    void eserListele();

    void eserSil(int id);

    void fiyatGuncelle(int id, double fiyat);

    // =====================
    // SERGİ
    // =====================
    void sergiEkle(Sergi sergi);

    void sergiListele();

    // =====================
    // SANATÇI
    // =====================
    void sanatciEkle(String isim, String email, String sifre, String telefon);

    // =====================
    // 🔥 SATIŞ (BEHAVIORAL PATTERN)
    // =====================
    void siparisOlustur(Musteri musteri, Eser eser);
}