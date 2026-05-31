package service;

import entity.Eser;
import factory.EserFactory;
import factory.EserTuru;
import repository.EserRepository;

import java.util.List;

public class EserService {

    private final EserRepository repo = new EserRepository();

    // Eser Ekleme
    public void eserEkle(EserTuru tur, int id, String isim, int yil, double fiyat, String durum, int sanatciId, Integer sergiId) {
        Eser eser = EserFactory.eserOlustur(tur, id, isim, yil, fiyat, durum, null );
        repo.kaydet(eser, tur.name(), sanatciId, sergiId);
    }

    // Eser Listeleme
    public void eserListele() {
        List<Eser> liste = repo.listele();
        for (Eser e : liste) {
            System.out.println(e.getEserId() + " - " + e.getIsim() + " - " + e.getFiyat());
        }
    }

    // Fiyat Güncelleme
    public void fiyatGuncelle(int eserId, double fiyat) {
        repo.fiyatGuncelle(eserId, fiyat);
    }

    // Eser Silme
    public void eserSil(int eserId) {
        repo.sil(eserId);
    }

    public Eser getirById(int id) {
        return repo.bul(id);
    }
}