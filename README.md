# KarsaMahasiswa

**KarsaMahasiswa** adalah aplikasi katalog berbasis desktop (JavaFX GUI & Console CLI) yang dirancang untuk membantu mahasiswa mempromosikan dan mengelola berbagai penawaran produk kreatif, karya, maupun jasa secara terstruktur.

---

## Fitur Utama

* **Manajemen Penawaran (CRUD):** Menambah, melihat daftar dalam tabel, memperbarui (edit), dan menghapus data penawaran mahasiswa.
* **Dukungan Multi-Tipe Penawaran:** Membedakan entitas **Produk** (barang/karya) dan **Jasa** dengan formulir dinamis yang otomatis menyesuaikan kolom input berdasarkan jenis penawaran yang dipilih.
* **Pencarian Real-Time:** Menyaring data penawaran secara langsung berdasarkan kata kunci pada nama, kategori, deskripsi, maupun jenis layanan.
* **Validasi Input & Penanganan Eksepsi:** Mencegah penyimpanan data kosong, menolak harga bernilai negatif, dan menangani kesalahan format angka menggunakan `try-catch`.

---

## Arsitektur MVC & Penerapan Konsep PBO

Proyek ini menerapkan pola arsitektur **Model-View-Controller (MVC)** serta prinsip-prinsip **Pemrograman Berorientasi Objek (PBO)** dan **Clean Code**:

1. **Model (`Produk.java`, `Jasa.java`):**
   * Merepresentasikan entitas data serta aturan validasi bisnis (`IllegalArgumentException`).
   * **Encapsulation:** Seluruh atribut bersifat `private` dan diakses secara aman melalui metode *Getter* dan *Setter*.
   * **Inheritance:** Kelas `Jasa` mewarisi atribut dan perilaku dasar dari kelas induk `Produk` menggunakan kata kunci `extends` dan `super`.
   * **Polymorphism (Method Overriding):** Kelas `Jasa` menulis ulang (`@Override`) metode `tampilkanInfo()` untuk menambahkan informasi spesifik `jenisLayanan`.
2. **View (`karsa-view.fxml`):**
   * Antarmuka pengguna berbasis JavaFX FXML yang memisahkan tata letak visual dari logika program.
3. **Controller (`KarsaMahasiswaController.java`):**
   * Menangani interaksi pengguna (*event handling*), menghubungkan data Model ke `TableView` melalui `ObservableList`, serta mengelola koleksi polimorfik `ArrayList<Produk>`.
4. **Entry Point (`KarsaMahasiswaApp.java` & `KarsaMahasiswa.java`):**
   * `KarsaMahasiswaApp.java` bertugas memuat `karsa-view.fxml` ke dalam `Scene` dan menampilkannya pada `Stage` utama.
   * `KarsaMahasiswa.java` menyediakan alternatif antarmuka berbasis konsol (*Command Line Interface*).

---

## Struktur Proyek

```text
KarsaMahasiswa/
├── pom.xml                                                 # Konfigurasi Maven, JavaFX, dan JUnit 5
├── README.md                                               # Dokumentasi utama proyek
└── src/
    ├── main/
    │   ├── java/com/mycompany/karsamahasiswa/
    │   │   ├── Produk.java                                 # Model induk untuk entitas Produk
    │   │   ├── Jasa.java                                   # Model turunan untuk entitas Jasa
    │   │   ├── KarsaMahasiswaApp.java                      # Entry point aplikasi JavaFX GUI
    │   │   ├── KarsaMahasiswaController.java               # Controller logika & event handler UI
    │   │   └── KarsaMahasiswa.java                         # Aplikasi versi Console (CLI)
    │   └── resources/com/mycompany/karsamahasiswa/
    │       └── karsa-view.fxml                             # Desain antarmuka pengguna (View)
    └── test/
        └── java/com/mycompany/karsamahasiswa/
            └── KarsaMahasiswaTest.java                     # Unit Test JUnit 5 (pola Arrange-Act-Assert)
```

---

## Prasyarat Sistem

* **Java Development Kit (JDK):** Versi 17 atau lebih baru (proyek dikonfigurasi menggunakan JDK 26).
* **Apache Maven:** Versi 3.8 atau lebih baru.
* **IDE:** Apache NetBeans, IntelliJ IDEA, atau VS Code dengan dukungan ekstensi Java & Maven.

---

## Cara Menjalankan Aplikasi

### Melalui Apache NetBeans
1. Buka proyek **KarsaMahasiswa** di Apache NetBeans.
2. Klik kanan pada nama proyek di panel **Projects**, lalu pilih **Build with Dependencies** untuk memastikan seluruh pustaka JavaFX dan JUnit 5 terunduh.
3. Klik kanan pada nama proyek **KarsaMahasiswa**, lalu pilih **Run** (atau jalankan file `KarsaMahasiswaApp.java` untuk membuka tampilan GUI).

### Melalui Terminal / Command Prompt (Maven)
Jalankan perintah berikut di direktori utama proyek (sejajar dengan `pom.xml`):

```bash
mvn clean javafx:run
```

---

## Cara Menjalankan Pengujian (Unit Testing)

Proyek ini dilengkapi dengan pengujian otomatis menggunakan **JUnit 5** (`KarsaMahasiswaTest.java`) yang mencakup skenario normal, kasus batas (*edge cases*), polimorfisme koleksi, dan pengujian eksepsi (`IllegalArgumentException`).

### Melalui Apache NetBeans
1. Buka file `src/test/java/com/mycompany/karsamahasiswa/KarsaMahasiswaTest.java`.
2. Klik kanan pada area kode editor, lalu pilih **Test File** (atau tekan **`Ctrl + F6`**).
3. Periksa hasil pengujian pada panel **Test Results** di bagian bawah layar dan pastikan seluruh skenario berstatus **Passed**.

### Melalui Terminal / Command Prompt (Maven)
```bash
mvn test
```