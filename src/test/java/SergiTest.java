import entity.Sergi;
import facade.GaleriFacade;
import facade.IGaleriFacade;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class SergiTest {

    IGaleriFacade facade = new GaleriFacade();

    // Sergi ekleme testi
    @Test
    public void sergiEklemeTesti() {

        Sergi sergi = new Sergi(
                1,
                "Modern Sanat Sergisi",
                LocalDate.of(2026, 5, 1),
                LocalDate.of(2026, 6, 1),
                1
        );

        assertDoesNotThrow(() -> facade.sergiEkle(sergi));
    }

    // Veri doğrulama testi
    @Test
    public void sergiVeriKontrolTesti() {

        Sergi sergi = new Sergi(
                2,
                "Deneme Sergisi",
                LocalDate.now(),
                LocalDate.now().plusDays(10),
                1
        );

        facade.sergiEkle(sergi);

        assertEquals("Deneme Sergisi", sergi.getIsim());
        assertEquals(1, sergi.getSanatciId());
        assertNotNull(sergi.getBaslangicTarihi());
        assertNotNull(sergi.getBitisTarihi());
    }

    // Geçersiz tarih testi
    @Test
    public void gecersizTarihTesti() {

        Sergi sergi = new Sergi(
                3,
                "Hatalı Sergi",
                LocalDate.now(),
                LocalDate.now().minusDays(5),
                1
        );

        boolean invalid = sergi.getBitisTarihi().isBefore(sergi.getBaslangicTarihi());

        assertTrue(invalid);
    }

    //NULL testi
    @Test
    public void nullDegerTesti() {

        assertThrows(Exception.class, () -> {
            Sergi sergi = new Sergi(
                    4,
                    null,
                    null,
                    null,
                    1
            );

            facade.sergiEkle(sergi);
        });
    }

    // Sergi listeleme testi
    @Test
    public void sergiListelemeTesti() {

        assertDoesNotThrow(() -> facade.sergiListele());
    }

    // Birden fazla sergi ekleme testi
    @Test
    public void cokluSergiEklemeTesti() {

        for (int i = 0; i < 3; i++) {

            Sergi sergi = new Sergi(
                    i,
                    "Sergi " + i,
                    LocalDate.now(),
                    LocalDate.now().plusDays(5),
                    1
            );

            facade.sergiEkle(sergi);
        }
    }
}