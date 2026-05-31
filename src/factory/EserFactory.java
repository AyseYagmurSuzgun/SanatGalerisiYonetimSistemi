package factory;

import entity.*;
import state.SergideState;

public class EserFactory {

    public static Eser eserOlustur(
            EserTuru tur,
            int eserId,
            String isim,
            int yil,
            double fiyat,
            String durum,
            String resimYolu
    ) {

        if (tur == null) {
            throw new IllegalArgumentException("Tür boş olamaz");
        }

        if (isim == null || isim.isEmpty()) {
            throw new IllegalArgumentException("İsim boş olamaz");
        }

        if (fiyat < 0) {
            throw new IllegalArgumentException("Fiyat negatif olamaz");
        }

        Eser eser;

        if (tur == EserTuru.TABLO) {
            eser = new Tablo(eserId, isim, yil, fiyat, durum, resimYolu);
        }
        else if (tur == EserTuru.SERAMIK) {
            eser = new Seramik(eserId, isim, yil, fiyat, durum, resimYolu);
        }
        else if (tur == EserTuru.FOTOGRAF) {
            eser = new Fotograf(eserId, isim, yil, fiyat, durum, resimYolu);
        }
        else {
            throw new IllegalArgumentException("Geçersiz tür");
        }

        return eser;
    }
}