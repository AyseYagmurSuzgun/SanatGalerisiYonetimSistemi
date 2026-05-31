package service;

import entity.*;
import repository.SiparisRepository;

import java.util.Date;

public class SiparisService {

    private final SiparisRepository repo = new SiparisRepository();

    public void siparisOlustur(Musteri musteri, Eser eser) {

        // 1. VALIDATION
        if (musteri == null) {
            throw new IllegalArgumentException("Müşteri null olamaz");
        }

        if (eser == null) {
            throw new IllegalArgumentException("Eser null olamaz");
        }

        if ("SATILDI".equals(eser.getDurumAdi())) {
            throw new IllegalStateException("Eser zaten satılmış");
        }

        // 2. STATE CHANGE
        eser.sat();

        // 3. SIPARIS OLUŞTUR
        Siparis siparis = new Siparis();
        siparis.setMusteri(musteri);
        siparis.setTarih(new Date());

        // 4. DETAY
        SiparisDetay detay = new SiparisDetay();
        detay.setEser(eser);
        detay.setSatisFiyati(eser.getFiyat());

        siparis.getDetaylar().add(detay);

        // 5. DB
        repo.kaydet(siparis);

        System.out.println("Sipariş başarıyla oluşturuldu.");
    }
}