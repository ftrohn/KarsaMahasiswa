package com.mycompany.karsamahasiswa;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Testing untuk memverifikasi fungsionalitas Model Produk dan Jasa
 * menggunakan pola Arrange-Act-Assert (AAA).
 */
public class KarsaMahasiswaTest {

    @Test
    void testBuatProdukNormal() {
        // Arrange (Siapkan data)
        Produk produk = new Produk(
                "Brownies Lumer",
                "Brownies cokelat homemade",
                "Kuliner",
                25000,
                "@browniesmhs"
        );

        // Act & Assert (Jalankan & verifikasi hasil)
        assertEquals("Brownies Lumer", produk.getNama());
        assertEquals("Kuliner", produk.getKategori());
        assertEquals(25000.0, produk.getHarga(), 0.001);
        assertEquals("@browniesmhs", produk.getKontak());
    }

    @Test
    void testBuatJasaDanInheritance() {
        // Arrange
        Jasa jasa = new Jasa(
                "CleanKost Kilat",
                "Jasa bersih-bersih kamar kost",
                "Jasa",
                35000,
                "08123456789",
                "Kebersihan"
        );

        // Act & Assert
        assertTrue(jasa instanceof Produk); // Membuktikan Jasa adalah turunan Produk
        assertEquals("CleanKost Kilat", jasa.getNama());
        assertEquals("Kebersihan", jasa.getJenisLayanan());
    }

    @Test
    void testEditAtributDenganSetter() {
        // Arrange
        Produk produk = new Produk("Gantungan Kunci", "Akrilik custom", "Kerajinan", 10000, "@craftmhs");

        // Act
        produk.setNama("Gantungan Kunci Akrilik");
        produk.setHarga(15000);

        // Assert
        assertEquals("Gantungan Kunci Akrilik", produk.getNama());
        assertEquals(15000.0, produk.getHarga(), 0.001);
    }

    @Test
    void testKasusBatasHargaNol() {
        // Arrange & Act (Harga 0 diperbolehkan untuk layanan/karya gratis)
        Produk produkGratis = new Produk("E-Book Modul Java", "Gratis untuk mahasiswa", "Edukasi", 0, "@unilacode");

        // Assert
        assertEquals(0.0, produkGratis.getHarga(), 0.001);
    }

    @Test
    void testPolymorphismDalamArrayList() {
        // Arrange
        ArrayList<Produk> daftar = new ArrayList<>();
        daftar.add(new Produk("Keripik Pisang", "Rasa cokelat", "Kuliner", 12000, "@pisangku"));
        daftar.add(new Jasa("Desain Poster", "Revisi 2x", "Jasa", 30000, "@desainmhs", "Desain Grafis"));

        // Act & Assert
        assertEquals(2, daftar.size());
        assertFalse(daftar.get(0) instanceof Jasa);
        assertTrue(daftar.get(1) instanceof Jasa);
    }

    @Test
    void testHargaNegatifMelemparException() {
        // Assert: Memastikan pembuatan produk dengan harga negatif melempar IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            new Produk("Produk Error", "Deskripsi", "Kuliner", -5000, "@test");
        });
    }

    @Test
    void testNamaKosongMelemparException() {
        // Assert: Memastikan nama kosong melempar IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            new Jasa("", "Deskripsi", "Jasa", 20000, "@test", "Kebersihan");
        });
    }
}