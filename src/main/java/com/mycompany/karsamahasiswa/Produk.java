package com.mycompany.karsamahasiswa;

/**
 * Kelas Model yang merepresentasikan entitas penawaran produk mahasiswa.
 */
public class Produk {
    private String nama;
    private String deskripsi;
    private String kategori;
    private double harga;
    private String kontak;

    /**
     * Membuat objek Produk baru.
     *
     * @param nama      nama produk atau karya
     * @param deskripsi keterangan detail produk
     * @param kategori  kategori bidang produk
     * @param harga     harga produk (tidak boleh negatif)
     * @param kontak    nomor telepon atau akun media sosial
     * @throws IllegalArgumentException jika nama kosong atau harga bernilai negatif
     */
    public Produk(String nama, String deskripsi, String kategori,
                  double harga, String kontak) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama produk tidak boleh kosong.");
        }
        if (harga < 0) {
            throw new IllegalArgumentException("Harga tidak boleh bernilai negatif.");
        }
        this.nama = nama;
        this.deskripsi = deskripsi;
        this.kategori = kategori;
        this.harga = harga;
        this.kontak = kontak;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama produk tidak boleh kosong.");
        }
        this.nama = nama;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public double getHarga() {
        return harga;
    }

    /**
     * Mengubah harga produk.
     *
     * @param harga harga baru (harus >= 0)
     * @throws IllegalArgumentException jika harga kurang dari 0
     */
    public void setHarga(double harga) {
        if (harga < 0) {
            throw new IllegalArgumentException("Harga tidak boleh bernilai negatif.");
        }
        this.harga = harga;
    }

    public String getKontak() {
        return kontak;
    }

    public void setKontak(String kontak) {
        this.kontak = kontak;
    }

    /**
     * Menampilkan informasi lengkap produk ke konsol.
     */
    public void tampilkanInfo() {
        System.out.println("Nama      : " + nama);
        System.out.println("Deskripsi : " + deskripsi);
        System.out.println("Kategori  : " + kategori);
        System.out.println("Harga     : Rp" + harga);
        System.out.println("Kontak    : " + kontak);
    }
}