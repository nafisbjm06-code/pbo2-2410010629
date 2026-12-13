# Eksperimen Praktikum 6

1. Tambahkan satu buku, tutup aplikasi, lalu jalankan lagi. Bandingkan dengan perilaku aplikasi Pertemuan 10.
   Jawaban: Buku yang baru ditambahkan tetap tersimpan dan muncul kembali pada tabel saat aplikasi ditutup lalu dijalankan lagi, karena data disimpan secara permanen ke database MySQL (`pbo2_perpustakaan`) melalui `BukuDaoJdbc`. Berbeda dengan Pertemuan 10 (`BukuDaoMemori`), data hanya disimpan di dalam `List` di memori (RAM) sehingga perubahan akan hilang dan kembali ke data contoh awal setiap kali aplikasi ditutup dan dijalankan ulang.

2. Pilih buku `PBO-001` lalu klik Hapus. Mengapa penghapusan ditolak, dan dari mana pesan tersebut berasal?
   Jawaban: Penghapusan ditolak karena buku `PBO-001` masih direferensikan oleh foreign key pada tabel `peminjaman` (sudah memiliki riwayat peminjaman), sehingga MySQL menolak perintah `DELETE` dengan melempar `SQLIntegrityConstraintViolationException`. Pesan `"Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman."` berasal dari blok `catch (SQLIntegrityConstraintViolationException e)` pada method `hapus(int id)` di kelas `BukuDaoJdbc`, yang membungkusnya menjadi `DataAksesException` lalu ditangkap oleh `BukuController.jalankan()` dan ditampilkan ke pengguna melalui `view.tampilkanKesalahan(...)` beserta detail penyebab dari JDBC.

3. Klik Stop di Laragon, lalu klik tombol Cari. Pesan apa yang muncul? Jalankan kembali MySQL setelahnya.
   Jawaban: Muncul dialog pesan kesalahan `"Data buku gagal dibaca."` disertai `Detail:` yang menampilkan pesan dari JDBC berupa `"Communications link failure ..."` karena koneksi ke server MySQL tidak aktif. Aplikasi tetap berjalan dan tidak berhenti mendadak karena `DataAksesException` ditangkap oleh method `jalankan()` di `BukuController`. Setelah MySQL dijalankan kembali di Laragon dan tombol Cari diklik lagi, data buku kembali tampil normal.

4. Di HeidiSQL, jalankan `UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001'`, lalu klik Cari di aplikasi. Mengapa tabel langsung berubah?
   Jawaban: Tabel langsung berubah menampilkan `'Pro Git Edisi 2'` karena setiap kali tombol Cari diklik, `BukuController.muatData()` memanggil `dao.semua()` atau `dao.cari(kata)` pada `BukuDaoJdbc` yang menjalankan query `SELECT` baru langsung ke database MySQL, bukan membaca salinan data yang tersimpan di memori. Data terbaru dari MySQL tersebut kemudian dikirim ke `view.tampilkanData(data)` untuk memperbarui `JTable`.

5. Ganti kembali `new BukuDaoJdbc()` menjadi `BukuDaoMemori.denganContoh()`. Apakah aplikasi masih berjalan saat MySQL mati?
   Jawaban: Ya, aplikasi tetap berjalan normal meskipun MySQL mati, karena `BukuDaoMemori` menyimpan dan membaca seluruh data di memori (`List<Buku>`) tanpa membuka koneksi ke MySQL melalui `Database`. Hal ini membuktikan manfaat pola DAO dan interface `BukuDao`: sumber penyimpanan data dapat diganti cukup dengan mengubah satu baris pada `AplikasiBuku` tanpa mengubah `BukuController` maupun kelas tampilan (`PanelBuku`, `DialogBuku`, `JendelaBuku`).
