package service;

import entity.Sanatci;
import repository.SanatciRepository;

import java.util.List;

public class SanatciService {

    private final SanatciRepository repo = new SanatciRepository();

    // Sanatçı ekleme
    public void sanatciEkle(String isim,
                            String email,
                            String sifre,
                            String telefon) {

        repo.ekle(isim, email, sifre, telefon);
    }

    // Listeleme
    public List<Sanatci> listele() {
        return repo.listele();
    }

    // Giriş kontrolü (mini auth - hocaya ekstra artı)
    public Sanatci girisYap(String email, String sifre) {

        Sanatci sanatci = repo.emailIleBul(email);

        if (sanatci != null &&
                sanatci.getSifre().equals(sifre)) {

            System.out.println("Giriş başarılı");
            return sanatci;
        }

        System.out.println("Hatalı giriş");
        return null;
    }
}