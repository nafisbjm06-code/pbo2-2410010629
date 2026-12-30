package id.ac.uniska.pbo2.siperpus.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import org.junit.jupiter.api.Test;

class FormatTest {

    @Test
    void formatDanParseTanggal() {
        LocalDate tanggal = LocalDate.of(2026, 12, 1);
        assertEquals("01/12/2026", Format.tanggal(tanggal));
        assertEquals("", Format.tanggal(null));
        assertEquals(tanggal, Format.parseTanggal(" 01/12/2026 "));
    }

    @Test
    void tanggalTidakValidDitolak() {
        assertThrows(DateTimeParseException.class, () -> Format.parseTanggal("31/02/2026"));
        assertThrows(DateTimeParseException.class, () -> Format.parseTanggal("2026-12-01"));
    }

    @Test
    void formatRupiahDenganPemisahRibuan() {
        assertEquals("Rp0", Format.rupiah(0));
        assertEquals("Rp3.000", Format.rupiah(3000));
        assertEquals("Rp125.000", Format.rupiah(125000));
    }
}
