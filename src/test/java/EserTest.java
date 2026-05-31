import entity.*;
import factory.EserFactory;
import factory.EserTuru;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EserTest {

    // Tablo oluşturma testi
    @Test
    public void tabloOlusturmaTesti() {

        Eser eser = EserFactory.eserOlustur(
                EserTuru.TABLO,
                3,
                "Yıldızlı Gece",
                1889,
                5000000,
                "SERGIDE",
                null
        );

        assertNotNull(eser);
        assertTrue(eser instanceof Tablo);
        assertEquals("Yıldızlı Gece", eser.getIsim());
        assertEquals(1889, eser.getYil());
        assertEquals("SERGIDE", eser.getDurum().getDurumAdi());
    }

    // Seramik oluşturma testi
    @Test
    public void seramikOlusturmaTesti() {

        Eser eser = EserFactory.eserOlustur(
                EserTuru.SERAMIK,
                4,
                "İznik Vazo",
                1600,
                3000000,
                "SERGIDE",
                null
        );

        assertNotNull(eser);
        assertTrue(eser instanceof Seramik);
    }

    // Fotoğraf oluşturma testi
    @Test
    public void fotografOlusturmaTesti() {

        Eser eser = EserFactory.eserOlustur(
                EserTuru.FOTOGRAF,
                5,
                "Afgan Kızı",
                1984,
                1000000,
                "SERGIDE",
                null
        );

        assertNotNull(eser);
        assertTrue(eser instanceof Fotograf);
    }

    // Veri doğrulama testi
    @Test
    public void veriDogruAtaniyorMu() {

        Eser eser = EserFactory.eserOlustur(
                EserTuru.TABLO,
                5,
                "Mona Lisa",
                1503,
                10000000,
                "SERGIDE",
                null
        );

        assertEquals(5, eser.getEserId());
        assertEquals("Mona Lisa", eser.getIsim());
        assertEquals(1503, eser.getYil());
        assertEquals(10000000, eser.getFiyat());
        assertEquals("SERGIDE", eser.getDurum().getDurumAdi());
    }

    // NULL Tür Testi
    @Test
    public void nullTurTesti() {

        assertThrows(IllegalArgumentException.class, () -> {
            EserFactory.eserOlustur(null, 6, "X", 0, 0, "SERGIDE", null);
        });
    }

    // Negatif Fiyat Testi
    @Test
    public void negatifFiyatTesti() {

        assertThrows(IllegalArgumentException.class, () -> {
            EserFactory.eserOlustur(EserTuru.TABLO, 7, "Test", 2000, -1000, "SERGIDE", null);
        });
    }

    // NULL İsim Testi
    @Test
    public void nullIsimTesti() {

        assertThrows(IllegalArgumentException.class, () -> {
            EserFactory.eserOlustur(EserTuru.TABLO, 8, null, 2000, 1000, "SERGIDE", null);
        });
    }
}
