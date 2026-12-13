# Eksperimen Praktikum 6

1. Di `AplikasiBuku`, ganti `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoMemori()`. Apa yang tampil saat aplikasi dibuka, dan kelas mana saja yang perlu diubah?
   Jawaban: Saat aplikasi dibuka, tabel tampil kosong tanpa baris data dan `statusLabel` di bagian bawah menampilkan teks `Menampilkan 0 buku`, sedangkan tombol `Ubah` dan `Hapus` dalam keadaan nonaktif. Kelas yang perlu diubah hanya `AplikasiBuku` saja (1 kelas), karena `PanelBuku`, `DialogBuku`, `JendelaBuku`, dan `BukuController` tidak bergantung langsung pada cara inisialisasi data.

2. Tambahkan buku berkode `PBO-001`. Perhatikan isi dialog yang muncul kembali setelah pesan kesalahan.
   Jawaban: Setelah pesan kesalahan `"Kode PBO-001 sudah dipakai buku lain."` ditutup, dialog `Tambah Buku` langsung terbuka kembali dengan seluruh isian yang sebelumnya diketik (kode, judul, penulis, tahun terbit, dan stok) masih terisi lengkap. Hal ini karena pada `BukuController.tambah()`, variabel `isian` dikirim kembali sebagai parameter `awal` ke `view.tampilkanDialog("Tambah Buku", isian)` di dalam perulangan `while (true)`, sehingga pengguna cukup memperbaiki kode saja tanpa mengetik ulang.

3. Coba pindahkan pemanggilan `dao.hapus` ke dalam `PanelBuku`. Kelas apa yang sekarang harus diimpor oleh `PanelBuku`, dan mengapa hal ini melanggar pola MVC?
   Jawaban: `PanelBuku` harus mengimpor `id.ac.uniska.pbo2.siperpus.dao.BukuDao` (dan menyimpan referensi/field `BukuDao`). Hal ini melanggar pola MVC karena melanggar aturan pemisahan tanggung jawab: View seharusnya hanya menyusun komponen dan menampilkan data serta tidak boleh mengenal atau memanggil DAO secara langsung; urusan akses data dan alur aksi adalah tanggung jawab Controller (`BukuController`).

4. Tambahkan method `List<Buku> stokHabis();` pada interface `BukuDao`. Kelas mana yang langsung gagal dikompilasi, dan mengapa?
   Jawaban: Kelas `BukuDaoMemori` langsung gagal dikompilasi dengan error bahwa `BukuDaoMemori` bukan kelas abstract dan tidak mengoverride abstract method `stokHabis()` di `BukuDao`. Hal ini terjadi karena `BukuDaoMemori` mengimplementasikan (`implements`) kontrak interface `BukuDao`, sehingga wajib menyediakan implementasi untuk seluruh method yang dideklarasikan pada interface tersebut.

5. Di tab Design `PanelBuku`, tambahkan tombol `Cetak` ke `tombolPanel` tanpa membuat event. Kelas mana yang perlu diubah agar tombol itu melakukan sesuatu, dan mengapa bukan `PanelBuku`?
   Jawaban: Kelas yang perlu diubah adalah `PanelBuku` hanya untuk menambahkan getter `getCetakButton()`, sedangkan logika aksi dan pemasangan `ActionListener` ditulis di kelas `BukuController`. Logika aksinya bukan ditaruh di `PanelBuku` karena dalam pola MVC, View (`PanelBuku`) hanya bertanggung jawab atas tampilan dan ekspos komponen, sementara Controller (`BukuController`) yang menanggapi aksi pengguna, memanggil DAO/model, lalu memperbarui View.
