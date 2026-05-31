package uygulama;

import entity.Eser;
import entity.Musteri;
import entity.Sanatci;
import entity.Sergi;
import factory.EserFactory;
import factory.EserTuru;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@ComponentScan(basePackages = {"database", "entity", "facade", "factory", "repository", "service", "state", "view", "controller"})
public class Main {

    public static List<Sanatci> sanatciListesi = new ArrayList<>();
    public static List<Musteri> musteriListesi = new ArrayList<>();
    public static List<Eser> eserListesi = new ArrayList<>();
    public static List<Sergi> sergiListesi = new ArrayList<>();

    public static void main(String[] args) {
        varsayilanVerileriYukle();

        SpringApplication.run(Main.class, args);
        System.out.println("🚀 Sanat Galerisi Web Uygulaması Başlatıldı! Tarayıcıdan http://localhost:8080 adresine gidin.");
    }

    private static void varsayilanVerileriYukle() {
        // Hazır Sanatçılar (Şifreleri: 123)
        sanatciListesi.add(new Sanatci(1, "Leonardo da Vinci", "leonardo@galeri.com", "123", "555-111", "SANATCI"));
        sanatciListesi.add(new Sanatci(2, "Vincent van Gogh", "vincent@galeri.com", "123", "555-222", "SANATCI"));

        // Hazır Müşteri (Şifre: 123)
        musteriListesi.add(new Musteri(1, "Ahmet Yılmaz", "ahmet@mail.com", "123", 25, "ERKEK", "555-333", "MUSTERI"));

        // Hazır Eserler
        eserListesi.add(EserFactory.eserOlustur(EserTuru.TABLO, 1, "Mona Lisa", 1503, 9000000.0, "SERGIDE", null));
        eserListesi.add(EserFactory.eserOlustur(EserTuru.TABLO, 2, "Yıldızlı Gece", 1889, 7500000.0, "SERGIDE", null));
        eserListesi.add(EserFactory.eserOlustur(EserTuru.SERAMIK, 3, "Antik Toprak Vazo", 1650, 450000.0, "SERGIDE", null));
    }
}