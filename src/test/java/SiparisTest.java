import entity.Eser;
import entity.Musteri;
import factory.EserFactory;
import factory.EserTuru;
import facade.GaleriFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import state.SatildiState;

import static org.junit.jupiter.api.Assertions.*;

public class SiparisTest {

    private GaleriFacade facade;
    private Musteri musteri;
    private Eser eser;

    @BeforeEach
    void setUp() {

        facade = new GaleriFacade();

        String uniqueEmail = "test_" + System.nanoTime() + "@mail.com";

        facade.sanatciEkle(
                "Test Sanatci",
                uniqueEmail,
                "1234",
                "5555555555"
        );

        eser = EserFactory.eserOlustur(
                EserTuru.TABLO,
                1,
                "Test Eser",
                2024,
                5000,
                "SERGIDE",
                null
        );

        musteri = new Musteri(
                1,
                "Ahmet",
                "ahmet@mail.com",
                "1234",
                25,
                "ERKEK",
                "5555555555",
                "MUSTERI"
        );
    }

    @Test
    void siparisOlusturmaBasariliTest() {

        assertDoesNotThrow(() -> {
            facade.siparisOlustur(musteri, eser);
        });
    }

    @Test
    void siparisSonrasiEserSatildiMiTest() {

        facade.siparisOlustur(musteri, eser);

        assertEquals("SATILDI", eser.getDurumAdi());
        assertTrue(eser.getDurum() instanceof SatildiState);
    }

    @Test
    void ayniEserIkinciKezSatilamazTest() {

        facade.siparisOlustur(musteri, eser);

        assertThrows(IllegalStateException.class, () -> {
            facade.siparisOlustur(musteri, eser);
        });
    }

    @Test
    void nullEserIleSiparisHataTest() {

        assertThrows(IllegalArgumentException.class, () -> {
            facade.siparisOlustur(musteri, null);
        });
    }

    @Test
    void nullMusteriIleSiparisHataTest() {

        assertThrows(IllegalArgumentException.class, () -> {
            facade.siparisOlustur(null, eser);
        });
    }

    @Test
    void eserDurumuStateKontrolTest() {

        facade.siparisOlustur(musteri, eser);

        assertTrue(eser.getDurum() instanceof SatildiState);
    }
}