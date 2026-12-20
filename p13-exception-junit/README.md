# Tangkapan layar (screenshot) panel Test Results yang menunjukkan 33 test lulus tanpa mengubah file test
<img width="1917" height="1020" alt="image" src="https://github.com/user-attachments/assets/e7308c27-6fd7-4975-93ba-bdda43c5eb74" />

## Catatan hasil eksperimen Praktikum 6
1. Mengubah DENDA_PER_HARI menjadi 2000 Test yang gagal (3 test):
kembaliTerlambatDikenaiDenda -> expected: <3000> but was: <6000>
hitungDendaSesuaiHariTerlambat (kembali 1 hari setelah jatuh tempo) -> expected: <1000> but was: <2000>
hitungDendaSesuaiHariTerlambat (kembali 5 hari setelah jatuh tempo) -> expected: <5000> but was: <10000> Penyebab: Tarif denda per hari berubah menjadi 2000, sedangkan hasil yang diharapkan pada unit test masih menggunakan tarif 1000 per hari.
2. Mengganti Math.max(0, hariTerlambat) * DENDA_PER_HARI menjadi hariTerlambat * DENDA_PER_HARI Test yang gagal (1 test):
hitungDendaSesuaiHariTerlambat (kembali -2 hari setelah jatuh tempo) -> expected: <0> but was: <-2000> Penyebab: Karena tidak dibatasi minimal 0, buku yang dikembalikan 2 hari sebelum jatuh tempo menghasilkan nilai denda negatif (-2000), padahal seharusnya 0.
3. Menjadikan pemeriksaan sudahKembali() sebagai komentar pada method kembalikan Test yang gagal (1 test):
kembalikanDuaKaliDitolak -> Expected id.ac.uniska.pbo2.siperpus.service.AturanPeminjamanException to be thrown, but nothing was thrown. Penyebab: Pengembalian kedua tidak ditolak dan tidak melempar AturanPeminjamanException, sehingga peminjaman yang sudah selesai bisa dikembalikan lagi.
4. Menghapus anotasi @BeforeEach pada PeminjamanServiceTest Test yang gagal/error (8 test):
pinjamMengurangiStokDanMenetapkanJatuhTempo, pinjamDitolakJikaStokHabis, pinjamDitolakJikaMencapaiBatas, pinjamDitolakJikaAnggotaTidakAda, kembaliTepatWaktu, kembaliTerlambatDikenaiDenda, kembalikanDuaKaliDitolak, dan tanggalKembaliSebelumPinjamDitolak -> NullPointerException (this.service is null / this.bukuDao is null). Penyebab: Method siapkanData() tidak dijalankan sebelum setiap test sehingga objek service, bukuDao, buku, dan anggota masih bernilai null. Hanya 4 test hitungDendaSesuaiHariTerlambat yang tetap lulus karena hitungDenda bersifat static dan tidak membutuhkan data dari siapkanData().

## deklarasi ai
tidak menggunakan ai
