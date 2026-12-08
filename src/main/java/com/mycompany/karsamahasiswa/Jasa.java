package com.mycompany.karsamahasiswa;

/**
 * Kelas Model turunan dari Produk yang merepresentasikan penawaran jasa mahasiswa.
 */
public class Jasa extends Produk {
    private String jenisLayanan;

    /**
     * Membuat objek Jasa baru.
     *
     * @param nama         nama penawaran jasa
     * @param deskripsi    keterangan detail jasa
     * @param kategori     kategori penawaran
     * @param harga        tarif jasa (tidak boleh negatif)
     * @param kontak       kontak penyedia jasa
     * @param jenisLayanan bidang atau sistem layanan jasa
     * @throws IllegalArgumentException jika jenisLayanan kosong atau validasi induk gagal
     */
    public Jasa(String nama, String deskripsi, String kategori,
                double harga, String kontak, String jenisLayanan) {
        super(nama, deskripsi, kategori, harga, kontak);
        if (jenisLayanan == null || jenisLayanan.trim().isEmpty()) {
            throw new IllegalArgumentException("Jenis layanan tidak boleh kosong.");
        }
        this.jenisLayanan = jenisLayanan;
    }

    public String getJenisLayanan() {
        return jenisLayanan;
    }

    public void setJenisLayanan(String jenisLayanan) {
        if (jenisLayanan == null || jenisLayanan.trim().isEmpty()) {
            throw new IllegalArgumentException("Jenis layanan tidak boleh kosong.");
        }
        this.jenisLayanan = jenisLayanan;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis layanan: " + jenisLayanan);
    }
}