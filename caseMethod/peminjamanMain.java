package caseMethod;
import java.util.Scanner;

public class peminjamanMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        Mahasiswa05 [] listMahasiswa = {
            new Mahasiswa05("22001", "Andi", "Teknik informatika"),
            new Mahasiswa05("22002", "Budi", "Teknik Informatika"),
            new Mahasiswa05("22003", "Citra", "Sistem Informasi Bisnis")
        };

        Buku [] listBuku = {
            new Buku("B001", "Algoritma", 2020),
            new Buku("B002", "Basis Data", 2019),
            new Buku("B003", "Pemrograman", 2021),
            new Buku("B004", "Fisika", 2024)
        };

        Peminjaman [] listPinjaman = {
            new Peminjaman(7, listMahasiswa[0], listBuku[0]),
            new Peminjaman(3, listMahasiswa[1], listBuku[1]),
            new Peminjaman(10, listMahasiswa[2], listBuku[2]),
            new Peminjaman(6, listMahasiswa[2], listBuku[3]),
            new Peminjaman(4, listMahasiswa[0], listBuku[1]),
        };

        int memilih;
        do {
            System.out.println("=== SISTEM PEMINJAMAN RUANG BACA JTI ===");
            System.out.println("1. Tampilkan Mahasiswa");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Tampilkan Peminjaman");
            System.out.println("4. Urutkan Berdasarkan Denda");
            System.out.println("5. Cari Berdasarkan NIM");
            System.out.println("0. Keluar");
            System.out.print("memilih Menu (0 - 5) : ");
            memilih = sc.nextInt();
            sc.nextLine();

            switch (memilih) {
                case 1 :
                    System.out.println("Daftar Mahasiswa :");
                    for (Mahasiswa05 mhs : listMahasiswa) mhs.tampilMahasiswa();
                    break;
                
                case 2 :
                    System.out.println("Daftar Buku");
                    for (Buku buku : listBuku) buku.tampilBuku();
                    break;

                case 3 :
                    System.out.println("Data Peminjaman");
                    for (Peminjaman p : listPinjaman) p.tampilPeminjaman();
                    break;

                case 4 :
                    mengurutkanDendaDesc(listPinjaman); 
                    System.out.println("Setelah Diurutkan (Denda Terbesar) :");
                    for (Peminjaman p : listPinjaman) {
                        p.tampilPeminjaman();
                    }
                    break;

                case 5 :
                    System.out.println("Masukkan NIM : ");
                    String mencariNIM = sc.next();
                    cariPeminjam (listPinjaman, mencariNIM);
                    break;
            }
        }
        while (memilih != 0);
    }

    static void mengurutkanDendaDesc(Peminjaman[] listPinjaman) {
        for (int i = 1; i < listPinjaman.length; i++) {
            Peminjaman temp = listPinjaman[i];
            int j = i - 1;
            while (j >= 0 && listPinjaman[j].denda < temp.denda) {
                listPinjaman[j + 1] = listPinjaman[j];
                j--;
            }
            listPinjaman[j + 1] = temp;
        }
    }

    static void cariPeminjam(Peminjaman[] arrayOfObject, String nim) {
        boolean ditemukan = false;
        for (Peminjaman p : arrayOfObject) {
            if (p.mhs.nim.equalsIgnoreCase(nim)) {
                p.tampilPeminjaman();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Data tidak Ditemukan.");
        }
    }
}
