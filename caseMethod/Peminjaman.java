package caseMethod;

public class Peminjaman {
    
    Mahasiswa05 mhs;
    Buku buku;
    int lamaPinjam;
    int batasPinjam = 5;
    int terlambat;
    int denda;

    Peminjaman (int lamaPnjm, Mahasiswa05 mhss, Buku book) {
        lamaPinjam = lamaPnjm;
        mhs = mhss;
        buku = book;
        hitungDenda();
    }

    void hitungDenda() {
        if (lamaPinjam > batasPinjam) {
            terlambat = lamaPinjam - batasPinjam;
            denda = terlambat * 2000;
        } else {
            terlambat = 0;
            denda = 0;    
        }
    }

    void tampilPeminjaman() {
        System.out.println("Nama : " + mhs.nama + " | Buku yang Dipinjam: " + buku.judul + " | Selama : " + lamaPinjam + " hari.");
        System.out.println("Terlambat selama " + terlambat + " hari | Dengan Denda : " + denda);
    }
}
