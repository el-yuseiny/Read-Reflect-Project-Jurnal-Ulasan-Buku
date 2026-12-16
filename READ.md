READ & REFLECT — PROJECT JURNAL ULASAN BUKU
  Struktur Data - UAS Semester Ganjil 2026/2027

Nama    : Moh. Ali Fikri Al-Husaini
NIM     : 250605110211
Kelas   : B
Judul   : Read & Reflect: Project Jurnal Ulasan Buku
          Berbasis Singly Linked List, Binary Search Tree,
          dan Insertion Sort

1. DESKRIPSI SINGKAT

Program ini adalah program jurnal ulasan buku berbasis Java
dengan antarmuka grafis Java Swing (ReadReflectGUI) serta
jalur cadangan berbasis konsol/terminal (pada mode
headless). Program digunakan untuk mencatat, melihat,
mencari, mengedit, menghapus, dan mengurutkan catatan
ulasan bacaan, serta menyimpan dan memuatnya otomatis
ke berkas teks lokal (journals_data.txt).

Fitur:
1. Tambah Jurnal Baru (Add New Journal)
2. Lihat Semua Jurnal & Detail Ulasan (View All Journals)
3. Cari Jurnal berdasarkan Judul (Search via BST)
4. Edit Jurnal (Sinkronisasi Linked List & BST)
5. Hapus Jurnal (Sinkronisasi Linked List & BST)
6. Urutkan Jurnal (Insertion Sort: Rating & Tanggal)
7. Simpan & Muat Otomatis (journals_data.txt)

Struktur data dan algoritma yang digunakan:
- Singly Linked List : Menyimpan urutan catatan jurnal
- Binary Search Tree : Indeks pencarian berdasarkan judul
                      jurnal (rekursif)
- Insertion Sort     : Mengurutkan jurnal berdasarkan
                      rating (tinggi ke rendah) atau
                      tanggal selesai (lama ke terbaru)
- File I/O (java.io) : Simpan/muat otomatis ke
                      journals_data.txt (bukan database)

Catatan: Seluruh struktur data dan algoritma inti dibuat
sendiri tanpa memakai koleksi struktur data bawaan Java
(seperti ArrayList, TreeMap, atau Collections.sort).

2. CARA MENJALANKAN PROGRAM

Syarat: Sudah install Java (JDK)

Cara 1 - Lewat Terminal / CMD:
1. Buka folder tempat berkas Main.java disimpan
2. Compile program:
   javac Main.java
3. Jalankan program:
   java Main

Cara 2 - Lewat NetBeans / VS Code / IntelliJ:
1. Buka folder atau project yang berisi Main.java
2. Buka berkas Main.java
3. Klik Run / Run File untuk menjalankan program

Catatan:
- Pada lingkungan berlayar, jendela GUI Read & Reflect
  akan terbuka otomatis.
- Jika dijalankan pada mode headless, program akan
  berjalan melalui menu konsol.

3. PANDUAN PENGGUNAAN PROGRAM

A. Mode GUI (Java Swing):
1. Tab "Add / Edit Journal":
   - Isi Journal Title, Book Title, Author, Date Completed
     (format YYYY-MM-DD), dan pilih Rating (1-5)
   - Isi Book Summary, Interesting Idea, Lesson Learned,
     dan Personal Opinion bila diperlukan
   - Klik "Save Journal" untuk menyimpan ke Linked List,
     BST, dan memperbarui journals_data.txt

2. Tab "Journals & Sort":
   - Pilih baris jurnal pada tabel untuk melihat detail
     ulasan lengkap di panel "Journal Detail"
   - Klik "Sort by Rating (High -> Low)" untuk mengurutkan
     berdasarkan rating tertinggi ke terendah
   - Klik "Sort by Date (Oldest -> Newest)" untuk
     mengurutkan berdasarkan tanggal selesai terlama ke
     terbaru (format YYYY-MM-DD)
   - Klik "Edit Selected" untuk memuat data jurnal ke
     form edit, lalu simpan perubahannya
   - Klik "Delete Selected" dan pilih "Yes" untuk
     menghapus jurnal dari Linked List, BST, dan file

3. Tab "Search (BST)":
   - Ketik Journal Title yang ingin dicari lalu tekan
     Enter atau klik "Search in BST"
   - Hasil pencarian akan tampil di area "Search Result"

B. Mode Konsol (jika berjalan pada mode headless):
- Pilih menu 1 s.d. 7 sesuai petunjuk di layar, lalu
  pilih 7 (Exit) untuk keluar dengan rapi.

Contoh Simulasi Cepat:
1. Tambah jurnal "Kebiasaan" (Atomic Habit, 2026-12-14,
   rating 5) -> Save Journal
2. Tambah jurnal "Bodoh amat" (2025-12-30, rating 4)
   -> Save Journal
3. Di tab Journals & Sort, klik "Sort by Date" -> urutan
   menjadi 2025-12-30 lalu 2026-12-14
4. Klik "Sort by Rating" -> urutan menjadi rating 5/5 lalu
   4/5
5. Di tab Search (BST), cari "Kebiasaan" -> detail jurnal
   muncul; cari judul yang tidak ada -> muncul pesan
   tidak ditemukan
6. Tutup jendela (X) lalu jalankan ulang program -> data
   otomatis termuat kembali dari journals_data.txt

4. HAL YANG PERLU DIPERHATIKAN

Biar program berjalan lancar dan data tetap konsisten:

1. Jangan gunakan Journal Title yang sama (duplikat)
   Akibat: Program menolak penyimpanan agar judul tetap
   unik dan tidak menimpa data yang sudah ada.

2. Gunakan format tanggal YYYY-MM-DD pada Date Completed
   Contoh benar: 2026-12-14
   Contoh kurang tepat: 14-12-2026 atau 14 Des 2026
   Akibat: Pengurutan berdasarkan tanggal memakai
   perbandingan string (compareTo), sehingga format
   YYYY-MM-DD diperlukan agar urutan kronologisnya tepat.

3. Pastikan Rating berada pada rentang 1 sampai 5
   Akibat: Input di luar rentang akan ditolak/dianggap
   tidak valid.

4. Pada mode konsol, jangan isi kolom angka dengan huruf
   Akibat: Program memberi peringatan agar memasukkan
   angka yang valid.

5. Jangan ubah nama file atau class utama sembarangan
   Akibat: Main.java memiliki class public Main, sehingga
   nama berkas harus tetap Main.java agar dapat
   di-compile dengan benar.

6. Perhatikan direktori kerja saat menjalankan program
   Akibat: Berkas journals_data.txt dibaca dan ditulis
   di direktori kerja tempat program dijalankan; jika
   dijalankan dari folder berbeda, file data bisa tidak
   terbaca di lokasi yang sama.

5. STRUKTUR BERKAS

- Main.java          : Berisi class Journal, Node,
                       JournalLinkedList (termasuk
                       Insertion Sort & file I/O),
                       BSTNode, JournalBST, ReadReflectGUI,
                       dan class Main
- journals_data.txt  : Berkas penyimpanan teks otomatis
                       (terbentuk/terbarui saat data
                       disimpan atau diubah)
- README.md / .txt   : Berkas panduan penggunaan ini
- Laporan Project    : Laporan UAS (PDF / Word)
```[cite: 2, 3, 4, 5, 6, 7, 10]

Kamu bisa menyimpan teks di atas sebagai `README.md` (agar langsung tampil di halaman repo GitHub) atau `README.txt` sesuai kebutuhan folder pengumpulanmu[cite: 8, 9, 10].