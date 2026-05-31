package entity;

public class Fotograf extends Eser {

    public Fotograf(int eserId, String isim,
                    int yil, double fiyat,
                    String durum,
                    String resimYolu) {

        super(eserId, isim, yil, fiyat, resimYolu);
    }

    @Override
    public void bilgileriGoster() {

        System.out.println(
                "Eser ID: " + getEserId() +
                        " | Fotoğraf: " + getIsim() +
                        " | Yıl: " + getYil() +
                        " | Fiyat: " + getFiyat() +
                        " | Durum: " +
                        getDurum().getDurumAdi()
        );
    }
}