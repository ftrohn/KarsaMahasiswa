package com.mycompany.karsamahasiswa;

import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class KarsaMahasiswaController {

    @FXML private TextField namaField;
    @FXML private TextField deskripsiField;
    @FXML private TextField kategoriField;
    @FXML private TextField hargaField;
    @FXML private TextField kontakField;
    @FXML private TextArea hasilArea;

    private final ArrayList<Produk> daftarProduk = new ArrayList<>();

    @FXML
    private void tambahProduk() {
        String nama = namaField.getText().trim();
        String deskripsi = deskripsiField.getText().trim();
        String kategori = kategoriField.getText().trim();
        String kontak = kontakField.getText().trim();
        String teksHarga = hargaField.getText().trim();

        if (nama.isEmpty() || deskripsi.isEmpty() || kategori.isEmpty()
                || kontak.isEmpty() || teksHarga.isEmpty()) {
            peringatan("Semua kolom harus diisi.");
            return;
        }

        try {
            double harga = Double.parseDouble(teksHarga);

            if (harga < 0 || !Double.isFinite(harga)) {
                peringatan("Harga harus berupa angka nol atau lebih.");
                return;
            }

            Produk produk;

            if (kategori.toLowerCase().startsWith("jasa")) {
                produk = new Jasa(
                        nama, deskripsi, kategori, harga, kontak, kategori);
            } else {
                produk = new Produk(
                        nama, deskripsi, kategori, harga, kontak);
            }

            daftarProduk.add(produk);

            hasilArea.appendText("Nama: " + produk.getNama()
                    + "\nDeskripsi: " + produk.getDeskripsi()
                    + "\nKategori: " + produk.getKategori()
                    + "\nHarga: Rp" + produk.getHarga()
                    + "\nKontak: " + produk.getKontak()
                    + "\n\n"
            );

            namaField.clear();
            deskripsiField.clear();
            kategoriField.clear();
            hargaField.clear();
            kontakField.clear();

        } catch (NumberFormatException e) {
            peringatan("Harga harus berupa angka, contoh: 25000.");
        }
    }

    private void peringatan(String pesan) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
    
    @FXML
    private void hapusTerakhir() {
        if (daftarProduk.isEmpty()) {
            peringatan("Belum ada penawaran yang bisa dihapus.");
            return;
        }

        daftarProduk.remove(daftarProduk.size() - 1);

        hasilArea.clear();

        for (Produk produk : daftarProduk) {
            hasilArea.appendText(
                    "Nama: " + produk.getNama()
                    + "\nDeskripsi: " + produk.getDeskripsi()
                    + "\nKategori: " + produk.getKategori()
                    + "\nHarga: Rp" + produk.getHarga()
                    + "\nKontak: " + produk.getKontak()
                    + "\n\n"
            );
        }
    }
}