# Character Manager – TP19/AP26

## Event Handling: Mouse, Key, Listener & Analisis MVC

Aplikasi desktop berbasis JavaFX untuk mengelola karakter dengan penerapan Event Handling, ChangeListener, dan arsitektur Model-View-Controller (MVC).

---

## 1. Identitas Mahasiswa

| Keterangan    | Informasi                      |
| ------------- | ------------------------------ |
| Nama          | Mutiara Fitri Salbilla Harahap |
| NIM           | 253303621258                   |
| Program Studi | Sarjana Sistem Informasi       |
| Fakultas      | Sains dan Teknologi            |
| Universitas   | Universitas Prima Indonesia    |
| Angkatan      | 2025                           |
| Mata Kuliah   | Java Visual                    |
| Tugas         | TP19/AP26                      |
| Tanggal       | 20 Desember 2026               |

---

## 2. Deskripsi Proyek

Character Manager merupakan aplikasi desktop berbasis JavaFX yang digunakan untuk mengelola data karakter. Aplikasi ini dikembangkan menggunakan konsep Object-Oriented Programming (OOP), Event Handling, dan pola arsitektur Model-View-Controller (MVC).

Pada TP19/AP26, aplikasi dikembangkan dengan menambahkan interaksi pengguna melalui mouse, keyboard, dan listener. Pengguna dapat menambahkan karakter, memilih karakter, melakukan filter berdasarkan role, menghapus karakter, serta melihat informasi karakter melalui tooltip.

Pengembangan ini bertujuan untuk memahami bagaimana JavaFX menangani event dan bagaimana pemisahan tanggung jawab antara Model, View, dan Controller diterapkan dalam aplikasi desktop.

## 3. Teknologi yang Digunakan

- Java JDK 21
- JavaFX 21.0.6
- Maven 3.10.2
- FXML
- Visual Studio Code
- Git dan GitHub

## 4. Fitur Aplikasi

1. **Add Character** – Menambahkan karakter baru berdasarkan nama, role, dan level.
2. **Name Counter** – Menampilkan jumlah karakter nama yang sedang diketik dengan batas maksimal 20 karakter.
3. **Input Validation** – Memvalidasi nama agar tidak kosong sebelum karakter disimpan.
4. **Save Button Control** – Tombol Save dinonaktifkan ketika input nama kosong.
5. **Keyboard Event** – Tombol ESC digunakan untuk mereset form.
6. **Card Hover** – Memberikan perubahan tampilan ketika mouse diarahkan ke card.
7. **Card Selection** – Memilih karakter dengan klik mouse dan menampilkan informasi karakter pada status bar.
8. **Double Click Event** – Menggunakan double-click pada card untuk memasukkan nama karakter ke input nama dan memberikan fokus pada TextField.
9. **Role Filter** – Menampilkan karakter berdasarkan jenis role melalui ComboBox.
10. **Delete Character** – Menghapus karakter yang sedang dipilih.
11. **Tooltip Character Information** – Menampilkan informasi HP dan Attack ketika mouse diarahkan ke card.
12. **MVC Architecture** – Memisahkan tanggung jawab Model, View, dan Controller.

## 5. Struktur Project

```text
tugastp19-ap26java/
│
├── pom.xml
├── README.md
│
├── screenshots/
│   ├── name-counter.png
│   ├── card-hover.png
│   ├── card-selected.png
│   └── filter-active.png
│
└── src/
    └── main/
        ├── java/
        │   ├── module-info.java
        │   └── com/unpri/charactermanager/
        │       ├── CharacterManagerApp.java
        │       ├── model/
        │       │   ├── Character.java
        │       │   ├── CharacterManager.java
        │       │   └── CharacterType.java
        │       └── view/
        │           └── CharacterController.java
        │
        └── resources/
            └── com/unpri/charactermanager/view/
                └── CharacterView.fxml
```

## 6. Dokumentasi Screenshot
![Name Counter](screenshots/name-counter.png)

![Card Hover](screenshots/card-hover.png)

![Selected Card](screenshots/card-selected.png)

![Filter Aktif](screenshots/filter-active.png)

### 6.1 Name Counter Aktif

Menampilkan perubahan jumlah karakter secara otomatis ketika pengguna mengetik nama karakter pada TextField.



### 6.2 Card Hover

Menampilkan perubahan tampilan card dan tooltip informasi HP serta Attack ketika pointer mouse diarahkan ke card karakter.



### 6.3 Selected Card dan Detail Status

Menampilkan card karakter yang dipilih serta informasi karakter pada bagian status aplikasi.



### 6.4 Filter Aktif

Menampilkan hasil filter berdasarkan role karakter. Jumlah karakter yang ditampilkan diperbarui sesuai hasil filter.



---

## 7. Tabel Pengujian

Pengujian dilakukan untuk memastikan setiap fitur dan mekanisme event handling berjalan sesuai kebutuhan.

| No. | Aksi Pengujian                          | Hasil yang Diharapkan                                      | Hasil Aktual |
| --- | --------------------------------------- | ---------------------------------------------------------- | ------------ |
| 1   | Membuka aplikasi                        | Aplikasi tampil tanpa error                                | Belum diuji  |
| 2   | Mengetik nama karakter                  | Name counter bertambah sesuai input                        | Belum diuji  |
| 3   | Mengosongkan nama                       | Tombol Save menjadi nonaktif                               | Belum diuji  |
| 4   | Mengetik kembali setelah error          | Pesan error menghilang                                     | Belum diuji  |
| 5   | Menekan tombol ESC pada name field      | Form kembali ke kondisi awal                               | Belum diuji  |
| 6   | Menekan tombol Save                     | Karakter baru ditambahkan                                  | Belum diuji  |
| 7   | Mengarahkan mouse ke card               | Tampilan card berubah saat hover                           | Belum diuji  |
| 8   | Mengarahkan mouse keluar dari card      | Tampilan card kembali normal                               | Belum diuji  |
| 9   | Mengklik card                           | Card terpilih dan detail status diperbarui                 | Belum diuji  |
| 10  | Memasukkan nama kosong melalui validasi | Karakter tidak disimpan                                    | Belum diuji  |
| 11  | Melakukan double-click pada card        | Nama karakter masuk ke name field dan field mendapat fokus | Belum diuji  |
| 12  | Memilih role pada filter                | Hanya karakter dengan role yang sesuai ditampilkan         | Belum diuji  |
| 13  | Memilih filter Semua                    | Semua karakter ditampilkan kembali                         | Belum diuji  |
| 14  | Mengklik Delete tanpa karakter terpilih | Tombol Delete tidak aktif                                  | Belum diuji  |
| 15  | Menghapus karakter terpilih             | Karakter dihapus dari daftar dan tampilan diperbarui       | Belum diuji  |

**Catatan:** Kolom hasil aktual diperbarui berdasarkan hasil pengujian langsung pada aplikasi.

## 8. Event Handler Map

Tabel berikut menjelaskan hubungan event, node, mekanisme registrasi, dan method yang digunakan dalam aplikasi.

| Event          | Node            | Registration                   | Method                    |
| -------------- | --------------- | ------------------------------ | ------------------------- |
| ActionEvent    | Save Button     | FXML `onAction`                | `handleSave()`            |
| KeyEvent       | Name Field      | FXML `onKeyPressed`            | `handleNameKey()`         |
| ActionEvent    | Filter ComboBox | FXML `onAction`                | `handleFilter()`          |
| ActionEvent    | Delete Button   | FXML `onAction`                | `handleDelete()`          |
| MouseEvent     | Character Card  | `setOnMouseEntered()`          | Hover handler             |
| MouseEvent     | Character Card  | `setOnMouseExited()`           | Exit hover handler        |
| MouseEvent     | Character Card  | `setOnMouseClicked()`          | Selection handler         |
| MouseEvent     | Character Card  | `setOnMouseClicked()`          | Double-click handler      |
| ChangeListener | Name Field      | `textProperty().addListener()` | Name counter dan validasi |

## 9. Fitur Tambahan: Tooltip Character Information

Salah satu fitur tambahan yang diterapkan pada aplikasi Character Manager adalah Tooltip Character Information.

Fitur ini memungkinkan pengguna melihat informasi HP (Hit Points) dan Attack karakter ketika pointer mouse diarahkan ke card karakter.

Informasi yang ditampilkan berasal dari data karakter yang dikelola oleh Model.

Contoh informasi tooltip:

- HP: 500
- Attack: 80

Fitur ini membantu pengguna melihat informasi statistik karakter dengan cepat tanpa harus melakukan interaksi tambahan.

Dari sisi Event Handling, fitur ini berkaitan dengan interaksi MouseEvent pada card. Controller menghubungkan informasi karakter dengan tooltip yang ditampilkan pada komponen terkait.

## 10. Penerapan Konsep MVC

Aplikasi menggunakan pola arsitektur Model-View-Controller (MVC).

### Model

Model bertanggung jawab mengelola data dan aturan bisnis aplikasi.

Class yang digunakan:

- `Character.java`
- `CharacterManager.java`
- `CharacterType.java`

Beberapa operasi pengelolaan data dilakukan melalui method `addCharacter()`, `findByName()`, `findByType()`, `removeCharacter()`, dan `getAllCharacters()`.

### View

View bertugas menampilkan antarmuka aplikasi menggunakan JavaFX dan FXML.

File utama:

- `CharacterView.fxml`

View menyediakan komponen input, tombol, ComboBox, Label, dan area daftar card karakter.

### Controller

Controller mengatur interaksi antara pengguna, View, dan Model.

File utama:

- `CharacterController.java`

Controller menerima event, melakukan validasi input, memanggil method Model, dan memperbarui tampilan aplikasi.

Penerapan MVC membantu menjaga struktur program agar lebih terorganisasi dan memudahkan pengembangan fitur berikutnya.

## 11. Regression Testing

Regression testing dilakukan untuk memastikan fitur dasar aplikasi tetap berjalan setelah penambahan fitur Event Handling pada TP19.

| No. | Fitur                            | Hasil Pengujian |
| --- | -------------------------------- | --------------- |
| 1   | Menampilkan data karakter awal   | Belum diuji     |
| 2   | Menambahkan karakter             | Belum diuji     |
| 3   | Menampilkan informasi karakter   | Belum diuji     |
| 4   | Validasi nama karakter           | Belum diuji     |
| 5   | Filter karakter berdasarkan role | Belum diuji     |
| 6   | Menghapus karakter               | Belum diuji     |

## 12. Cara Menjalankan Aplikasi

Pastikan Java JDK 21 dan Maven telah terpasang.

Buka terminal pada direktori project, kemudian jalankan:

```bash
mvn clean compile
```

Jika proses kompilasi berhasil, jalankan aplikasi menggunakan:

```bash
mvn javafx:run
```

## 13. Dokumentasi Analisis TP19

Dokumen analisis TP19/AP26 membahas konsep Event Handling, Event Source, Event Object, Event Handler, Event Registration, perbandingan FXML dan metode registrasi event, Event Capturing dan Event Bubbling, EventHandler dan ChangeListener, penerapan MVC, serta alur proses Save.

**Google Docs – Analisis Event Handling TP19/AP26:**

[Klik di sini untuk membuka dokumentasi Google Docs](https://docs.google.com/document/d/1lRl3rnEwzuq3XY0_lt-_53cDulopW4UUM8XcW2Uopho/edit?usp=sharing)

## 14. Kesimpulan

Melalui pengembangan TP19/AP26, aplikasi Character Manager telah menerapkan berbagai konsep Event Handling pada JavaFX, termasuk ActionEvent, MouseEvent, KeyEvent, dan ChangeListener.

Penerapan interaksi tersebut memungkinkan aplikasi merespons tindakan pengguna secara lebih dinamis. Selain itu, penggunaan arsitektur MVC membantu memisahkan pengelolaan data, tampilan, dan logika interaksi.

Pengembangan ini memberikan pemahaman mengenai penerapan Event Handling dalam aplikasi desktop serta pentingnya struktur kode yang terorganisasi agar aplikasi dapat dikembangkan&#x20;
