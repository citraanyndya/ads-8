package caseMethod;

public class LaporanMahasiswa {
    Mahasiswa05 mhs;
    int totalPinjam;
    int totalDenda;
    int totalTerlambat;

    LaporanMahasiswa (int totalPnjm, Mahasiswa05 mahass, int totalTrlmbt) {
        totalPinjam = totalPnjm;
        mhs = mahass;
        totalTerlambat = totalTrlmbt;
        hitungLaporan();
    }

    void hitungLaporan(Peminjaman[] listPeminjamans) {
        totalPinjam = 0;
        totalDenda = 0;
        totalTerlambat = 0;

        for (Peminjaman p : pinjam) {

        }
    }

    void tampilLaporan() {
        System.out.println("=== LAPORAN PER MAHASISWA ===");
        System.out.println("NIM : " + nim + " | Nama : " + nama + " | Total Pinjam : " + totalPinjam + " | Total Denda : " + totalDenda + " | Terlambat : " + totalTerlambat);
    }
}
