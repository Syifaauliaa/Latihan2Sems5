import java.time.*;
import java.time.temporal.ChronoUnit;

public class PenghitungUmur {
    private LocalDate tanggalLahir;
    private LocalDate tanggalHariIni;
    private int tahun;
    private int bulan;
    private int hari;
    private LocalDate ulangTahunBerikutnya;
    private long hariMenujuUlangTahun;

    // Konstruktor
    public PenghitungUmur(LocalDate tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
        this.tanggalHariIni = LocalDate.now();
        hitungUmur();
        hitungUlangTahunBerikutnya();
    }

    // Method utama untuk menghitung umur
    public void hitungUmur() {
        if (tanggalLahir.isAfter(tanggalHariIni)) {
            tahun = bulan = hari = 0;
            return;
        }

        Period p = Period.between(tanggalLahir, tanggalHariIni);
        tahun = p.getYears();
        bulan = p.getMonths();
        hari = p.getDays();
    }

    // Method untuk menghitung tanggal ulang tahun berikutnya
    public void hitungUlangTahunBerikutnya() {
        ulangTahunBerikutnya = tanggalLahir.withYear(tanggalHariIni.getYear());
        if (!ulangTahunBerikutnya.isAfter(tanggalHariIni)) {
            ulangTahunBerikutnya = ulangTahunBerikutnya.plusYears(1);
        }
        hariMenujuUlangTahun = ChronoUnit.DAYS.between(tanggalHariIni, ulangTahunBerikutnya);
    }

    // Getter
    public int getTahun() { return tahun; }
    public int getBulan() { return bulan; }
    public int getHari() { return hari; }
    public LocalDate getUlangTahunBerikutnya() { return ulangTahunBerikutnya; }
    public long getHariMenujuUlangTahun() { return hariMenujuUlangTahun; }

    // Method tambahan untuk menampilkan umur lengkap
    public String getUmurLengkap() {
        return tahun + " tahun, " + bulan + " bulan, " + hari + " hari";
    }

    public String getInfoUlangTahun() {
        return "Ulang tahun berikutnya: " + ulangTahunBerikutnya +
                " (" + hariMenujuUlangTahun + " hari lagi)";
    }

    // ====================== MAIN METHOD UNTUK TESTING ======================
    public static void main(String[] args) {
        // Contoh penggunaan tanpa GUI
        LocalDate tanggalLahir = LocalDate.of(2005, 10, 19); // contoh: 19 Oktober 2005
        PenghitungUmur umur = new PenghitungUmur(tanggalLahir);

        System.out.println("Tanggal lahir: " + tanggalLahir);
        System.out.println("Hari ini: " + LocalDate.now());
        System.out.println("Umur: " + umur.getUmurLengkap());
        System.out.println(umur.getInfoUlangTahun());
    }
}
