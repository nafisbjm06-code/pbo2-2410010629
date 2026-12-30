# Jawaban eksperimen Praktikum 6 dan Tugas 2;
## Eksperimen Praktikum 6

1. Di LaporanDaoJdbc.peminjamanAktif, ganti IS NULL menjadi = NULL. Apa yang tampil di halaman Peminjaman?  
   Jawaban: Tabel peminjaman jadi kosong dan tidak ada data yang muncul. Soalnya di SQL kalau mau cari data yang kosong itu tidak bisa pakai tanda sama dengan (= NULL), harus pakai IS NULL.

2. Pinjamkan buku kepada anggota yang sama sampai empat kali. Pesan apa yang muncul, dan kelas mana yang menghasilkannya?  
   Jawaban: Waktu pinjam yang ke-4 bakal muncul peringatan kalau anggota tersebut sudah meminjam 3 buku dan harus mengembalikan salah satu dulu. Pesan ini keluar dari kelas PeminjamanService lewat AturanPeminjamanException, terus ditampilkan ke layar oleh PeminjamanController.

3. Kembalikan buku dengan tanggal kembali setelah jatuh tempo. Buka tab Buku, lalu jelaskan mengapa stok langsung berubah tanpa menekan tombol apa pun.  
   Jawaban: Karena di JendelaUtama sudah dipasang event saat pindah tab. Jadi setiap kita klik tab Buku, aplikasinya otomatis ambil ulang data terbaru dari database, makanya stok langsung ikut berubah sendiri.

## Eksperimen Tugas 2

1. Pada halaman Laporan, isi 01/09/2026 sampai 30/09/2026 dan pilih status Terlambat. Mengapa hasilnya dapat berbeda jika dicoba pada hari lain?  
   Jawaban: Karena status Terlambat dicek berdasarkan tanggal hari ini (LocalDate.now()). Jadi kalau dibuka di hari yang berbeda, buku yang sebelumnya belum lewat jatuh tempo bisa saja jadi lewat dan masuk daftar terlambat.

2. Klik Ekspor CSV, lalu buka file di Excel. Apakah kolom Denda dapat dijumlahkan dengan rumus SUM?  
   Jawaban: Bisa dijumlahkan pakai SUM, soalnya data denda di TableModel aslinya disimpan dalam bentuk angka biasa (bukan tulisan Rp). Tulisan Rp cuma buat tampilan di aplikasi saja, jadi pas diekspor ke CSV isinya tetap angka murni dan bisa dihitung Excel.

3. Klik Cetak dan pilih Microsoft Print to PDF. Periksa judul dan nomor halaman pada file PDF.  
   Jawaban: Di hasil PDF-nya sudah ada judul laporan beserta rentang tanggalnya di bagian atas, dan ada nomor halaman (Halaman 1, dst.) di bagian bawah.
# Tangkapan layar (screenshot) Test Results dengan 39 test lulus;
<img width="1917" height="1020" alt="image" src="https://github.com/user-attachments/assets/45dcc6bc-494e-4af6-ad1f-02e3cf3c2ad3" />

# Deklarasi penggunaan AI: alat yang dipakai dan untuk keperluan apa, atau pernyataan tidak memakai AI.
tidak pakai ai
