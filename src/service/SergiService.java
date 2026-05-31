package service;

import entity.Eser;
import entity.Sergi;
import repository.SergiRepository;
import repository.EserRepository;

import java.util.List;

public class SergiService {

    private final SergiRepository sergiRepo = new SergiRepository();
    private final EserRepository eserRepo = new EserRepository();

    // Sergi ekleme
    public void sergiEkle(Sergi sergi) {
        sergiRepo.ekle(sergi);
    }

    // Sergi listeleme
    public void sergileriListele() {

        List<Sergi> liste = sergiRepo.listele();

        for (Sergi s : liste) {
            System.out.println(
                    s.getSergiId() + " | " +
                            s.getIsim() + " | " +
                            s.getBaslangicTarihi() + " | " +
                            s.getBitisTarihi()
            );
        }
    }

    // 🔥 KRİTİK ÖZELLİK: SERGİYE ESER EKLEME
    public void eseriSergiyeEkle(int eserId, int sergiId) {

        Eser eser = eserRepo.bul(eserId);
        Sergi sergi = sergiRepo.bul(sergiId);

        if (eser == null || sergi == null) {
            System.out.println("Eser veya Sergi bulunamadı");
            return;
        }

        // DB update
        eserRepo.sergiGuncelle(eserId, sergiId);

        // Domain tarafı (opsiyonel ama iyi)
        sergi.eserEkle(eser);

        System.out.println("Eser sergiye başarıyla eklendi");
    }
}