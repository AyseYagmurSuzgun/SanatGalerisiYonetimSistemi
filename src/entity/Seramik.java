package entity;

public class Seramik extends Eser {

    public Seramik(int eserId,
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
                        " | Seramik: " + getIsim() +
                        " | Yıl: " + getYil() +
                        " | Fiyat: " + getFiyat() +
                        " | Durum: " +
                        getDurum().getDurumAdi()
        );
    }
}