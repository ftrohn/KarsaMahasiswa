package com.mycompany.karsamahasiswa;

import java.util.ArrayList;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class KarsaMahasiswaController {

    @FXML private ComboBox<String> jenisBox;
    @FXML private TextField namaField;
    @FXML private TextField kategoriField;
    @FXML private VBox boxLayanan;
    @FXML private TextField layananField;
    @FXML private TextField hargaField;
    @FXML private TextField kontakField;
    @FXML private TextArea deskripsiField;
    @FXML private TextField cariField;

    @FXML private Button btnTambah;
    @FXML private Button btnSimpanEdit;
    @FXML private Label infoLabel;

    @FXML private TableView<Produk> tabelProduk;
    @FXML private TableColumn<Produk, String> kolomTipe;
    @FXML private TableColumn<Produk, String> kolomNama;
    @FXML private TableColumn<Produk, String> kolomKategori;
    @FXML private TableColumn<Produk, String> kolomHarga;
    @FXML private TableColumn<Produk, String> kolomKontak;
    @FXML private TableColumn<Produk, String> kolomDeskripsi;

    // Menyimpan semua objek Produk dan Jasa (Polymorphism)
    private final ArrayList<Produk> daftarProduk = new ArrayList<>();
    private final ObservableList<Produk> dataTabel = FXCollections.observableArrayList();

    // Menyimpan objek yang sedang dipilih untuk diedit
    private Produk produkSedangDiedit = null;

    @FXML
    public void initialize() {
        jenisBox.getItems().addAll("Produk", "Jasa");
        jenisBox.setValue("Produk");

        // Menghubungkan kolom tabel dengan metode Getter dari kelas Produk & Jasa
        kolomTipe.setCellValueFactory(data -> {
            if (data.getValue() instanceof Jasa) {
                return new SimpleStringProperty("Jasa");
            }
            return new SimpleStringProperty("Produk");
        });

        kolomNama.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNama()));
        kolomKategori.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getKategori()));
        kolomHarga.setCellValueFactory(data -> new SimpleStringProperty("Rp " + (int) data.getValue().getHarga()));
        kolomKontak.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getKontak()));

        kolomDeskripsi.setCellValueFactory(data -> {
            Produk p = data.getValue();
            if (p instanceof Jasa) {
                Jasa j = (Jasa) p; // Downcasting untuk mengambil atribut khusus Jasa
                return new SimpleStringProperty(p.getDeskripsi() + " (Layanan: " + j.getJenisLayanan() + ")");
            }
            return new SimpleStringProperty(p.getDeskripsi());
        });

        tabelProduk.setItems(dataTabel);

        // Event saat pengguna mengklik salah satu baris di tabel untuk diedit
        tabelProduk.getSelectionModel().selectedItemProperty().addListener((obs, lama, baru) -> {
            if (baru != null) {
                isiFormUntukEdit(baru);
            }
        });
    }

    @FXML
    private void cekJenisPenawaran() {
        boolean adalahJasa = "Jasa".equals(jenisBox.getValue());
        boxLayanan.setVisible(adalahJasa);
        boxLayanan.setManaged(adalahJasa);

        if (adalahJasa) {
            kategoriField.setText("Jasa");
            kategoriField.setDisable(true);
        } else {
            if ("Jasa".equals(kategoriField.getText())) {
                kategoriField.clear();
            }
            kategoriField.setDisable(false);
        }
    }

    @FXML
    private void tambahProduk() {
        String nama = namaField.getText().trim();
        String kategori = kategoriField.getText().trim();
        String teksHarga = hargaField.getText().trim();
        String kontak = kontakField.getText().trim();
        String deskripsi = deskripsiField.getText().trim();
        String layanan = layananField.getText().trim();
        boolean adalahJasa = "Jasa".equals(jenisBox.getValue());

        if (nama.isEmpty() || kategori.isEmpty() || teksHarga.isEmpty()
                || kontak.isEmpty() || deskripsi.isEmpty() || (adalahJasa && layanan.isEmpty())) {
            peringatan("Semua kolom harus diisi!");
            return;
        }

        try {
            double harga = Double.parseDouble(teksHarga);
            if (harga < 0) {
                peringatan("Harga tidak boleh negatif.");
                return;
            }

            Produk objekBaru;
            if (adalahJasa) {
                objekBaru = new Jasa(nama, deskripsi, kategori, harga, kontak, layanan);
            } else {
                objekBaru = new Produk(nama, deskripsi, kategori, harga, kontak);
            }

            daftarProduk.add(objekBaru);
            perbaruiTabel();
            resetForm();

        } catch (NumberFormatException e) {
            peringatan("Harga harus berupa angka, contoh: 25000.");
        }
    }

    private void isiFormUntukEdit(Produk p) {
        produkSedangDiedit = p;

        namaField.setText(p.getNama());
        kategoriField.setText(p.getKategori());
        hargaField.setText(String.valueOf((int) p.getHarga()));
        kontakField.setText(p.getKontak());
        deskripsiField.setText(p.getDeskripsi());

        if (p instanceof Jasa) {
            jenisBox.setValue("Jasa");
            layananField.setText(((Jasa) p).getJenisLayanan());
        } else {
            jenisBox.setValue("Produk");
            layananField.clear();
        }
        cekJenisPenawaran();

        // Kunci pilihan jenis saat edit agar fokus mengubah atribut objek
        jenisBox.setDisable(true);
        btnTambah.setDisable(true);
        btnSimpanEdit.setDisable(false);
        infoLabel.setText("Mode Edit aktif: ubah data di kiri lalu klik Simpan Edit.");
    }

    @FXML
    private void simpanEdit() {
        if (produkSedangDiedit == null) {
            return;
        }

        String nama = namaField.getText().trim();
        String kategori = kategoriField.getText().trim();
        String teksHarga = hargaField.getText().trim();
        String kontak = kontakField.getText().trim();
        String deskripsi = deskripsiField.getText().trim();
        String layanan = layananField.getText().trim();
        boolean adalahJasa = produkSedangDiedit instanceof Jasa;

        if (nama.isEmpty() || kategori.isEmpty() || teksHarga.isEmpty()
                || kontak.isEmpty() || deskripsi.isEmpty() || (adalahJasa && layanan.isEmpty())) {
            peringatan("Semua kolom harus diisi!");
            return;
        }

        try {
            double harga = Double.parseDouble(teksHarga);
            if (harga < 0) {
                peringatan("Harga tidak boleh negatif.");
                return;
            }

            // Memanfaatkan metode Setter dari kelas Produk (Encapsulation)
            produkSedangDiedit.setNama(nama);
            produkSedangDiedit.setKategori(kategori);
            produkSedangDiedit.setHarga(harga);
            produkSedangDiedit.setKontak(kontak);
            produkSedangDiedit.setDeskripsi(deskripsi);

            if (adalahJasa) {
                ((Jasa) produkSedangDiedit).setJenisLayanan(layanan);
            }

            tabelProduk.refresh();
            perbaruiTabel();
            resetForm();

        } catch (NumberFormatException e) {
            peringatan("Harga harus berupa angka, contoh: 25000.");
        }
    }

    @FXML
    private void hapusProduk() {
        Produk terpilih = tabelProduk.getSelectionModel().getSelectedItem();
        if (terpilih == null) {
            peringatan("Pilih baris data pada tabel yang ingin dihapus.");
            return;
        }

        daftarProduk.remove(terpilih);
        perbaruiTabel();
        resetForm();
    }

    @FXML
    private void cariProduk() {
        String kataKunci = cariField.getText().trim().toLowerCase();
        dataTabel.clear();

        for (Produk p : daftarProduk) {
            boolean cocokLayanan = (p instanceof Jasa)
                    && ((Jasa) p).getJenisLayanan().toLowerCase().contains(kataKunci);

            if (p.getNama().toLowerCase().contains(kataKunci)
                    || p.getKategori().toLowerCase().contains(kataKunci)
                    || p.getDeskripsi().toLowerCase().contains(kataKunci)
                    || cocokLayanan) {
                dataTabel.add(p);
            }
        }
    }

    @FXML
    private void resetForm() {
        produkSedangDiedit = null;
        namaField.clear();
        kategoriField.clear();
        layananField.clear();
        hargaField.clear();
        kontakField.clear();
        deskripsiField.clear();

        jenisBox.setDisable(false);
        jenisBox.setValue("Produk");
        cekJenisPenawaran();

        btnTambah.setDisable(false);
        btnSimpanEdit.setDisable(true);
        tabelProduk.getSelectionModel().clearSelection();
        infoLabel.setText("Klik baris pada tabel untuk mengedit data.");
    }

    private void perbaruiTabel() {
        cariProduk();
    }

    private void peringatan(String pesan) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Peringatan");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}