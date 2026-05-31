package entity;

public class Tablo extends Eser {

    public Tablo(int eserId,
                 String isim,
                 int yil,
                 double fiyat,
                 String durum,
                 String resimYolu) {

        super(eserId, isim, yil, fiyat, resimYolu);
    }

    @Override
    public void bilgileriGoster() {

        System.out.println(
                "Eser ID: " + getEserId() +
                        " | Tablo: " + getIsim() +
                        " | Yıl: " + getYil() +
                        " | Fiyat: " + getFiyat() +
                        " | Durum: " +
                        getDurum().getDurumAdi()
        );
    }
}