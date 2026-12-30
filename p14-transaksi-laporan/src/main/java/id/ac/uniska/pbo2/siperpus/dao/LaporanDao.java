package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.time.LocalDate;
import java.util.List;

/** Kontrak query laporan peminjaman dan rekap per buku. */
public interface LaporanDao {

    /** Daftar seluruh peminjaman yang belum dikembalikan. */
    List<BarisLaporan> peminjamanAktif();

    /** Daftar peminjaman dalam rentang tanggal pinjam sesuai penyaring status. */
    List<BarisLaporan> peminjaman(LocalDate dari, LocalDate sampai,
            StatusPeminjaman status, LocalDate acuan);

    /** Ringkasan jumlah peminjaman dan total denda setiap buku dalam rentang tanggal. */
    List<RekapBuku> rekapBuku(LocalDate dari, LocalDate sampai);
}
