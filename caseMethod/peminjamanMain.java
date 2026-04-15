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
            System.out.println("6. Tambahkan Data Peminjaman Buku");
            System.out.println("7. Menampilkan Seluruh Informasi Data Peminjaman");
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

                case 5:
                    System.out.print("Masukkan NIM: ");
                    String cariNIM = sc.next();

                    Peminjaman[] salinan = new Peminjaman[listPinjaman.length];
                    System.arraycopy(listPinjaman, 0, salinan, 0, listPinjaman.length);

                    for (int i = 0; i < salinan.length - 1; i++) {
                        for (int j = 0; j < salinan.length - i - 1; j++) {
                            if (salinan[j].mhs.nim.compareTo(salinan[j+1].mhs.nim) > 0) {
                                Peminjaman t = salinan[j];
                                salinan[j] = salinan[j+1];
                                salinan[j+1] = t;
                            }
                        }
                    }
                
                    int rendah = 0, tinggi = salinan.length - 1, indexKetemu = - 1;
                    while (rendah <= tinggi) {
                        int mid = (rendah + tinggi) / 2;
                        if (salinan[mid].mhs.nim.equals(cariNIM)) {
                            indexKetemu = mid;
                            break;
                        }
                        if (salinan[mid].mhs.nim.compareTo(cariNIM) < 0) rendah = mid + 1;
                        else tinggi = mid - 1;
                    }
                
                    if (indexKetemu != - 1) {
                        System.out.println("Data ditemukan (menggunakan binary) :");

                        int kiri = indexKetemu;
                        while (kiri >= 0 && salinan[kiri].mhs.nim.equals(cariNIM)) {
                            salinan[kiri].tampilPeminjaman();
                            kiri--;
                        }
                        int kanan = indexKetemu + 1;
                        while (kanan < salinan.length && salinan[kanan].mhs.nim.equals(cariNIM)) {
                            salinan[kanan].tampilPeminjaman();
                            kanan++;
                        }
                    } else {
                        System.out.println("Data tidak ditemukan!");
                    }
                    break;

                case 6:
                     System.out.print("Masukkan NIM: ");
                     String nimManual = sc.next();
                     System.out.print("Masukkan Kode Buku: ");
                     String kodeManual = sc.next();
                     System.out.print("Masukkan Lama Pinjam: ");
                     int lamaManual = sc.nextInt();

                     Mahasiswa05 mhsPick = null;
                     Buku bukuPick = null;

                     for (Mahasiswa05 mhs : listMahasiswa) {
                         if (mhs.nim.equals(nimManual)) mhsPick = mhs;
                     }

                     for (Buku buku : listBuku) {
                         if (buku.kodeBuku.equals(kodeManual)) bukuPick = buku;
                     }
                 
                     if (mhsPick == null && bukuPick == null) {
                         System.out.println("NIM dan Kode Buku tidak ditemukan!");
                     } else if (mhsPick == null) {
                         System.out.println("NIM tidak ditemukan!");
                     } else if (bukuPick == null) {
                        System.out.println("Kode Buku tidak ditemukan!");
                     }
                     else {
                         Peminjaman[] listBaru = new Peminjaman[listPinjaman.length + 1];
                         for (int i = 0; i < listPinjaman.length; i++) {
                             listBaru[i] = listPinjaman[i];
                         }
                         
                         listBaru[listBaru.length - 1] = new Peminjaman(lamaManual, mhsPick, bukuPick);
                         listPinjaman = listBaru;
                         System.out.println("Data peminjaman berhasil ditambahkan!");
                    }
                    break;
                 
                case 7:
                     int totalDenda = 0, hitungTerlambat = 0, hitungTepatWaktu = 0;
                     for (Peminjaman p : listPinjaman) {
                         totalDenda += p.denda;
                         if (p.terlambat > 0) hitungTerlambat++;
                         else hitungTepatWaktu++;
                     }
                     System.out.println("Total Denda Keseluruhan: Rp " + totalDenda);
                     System.out.println("Jumlah Peminjaman Terlambat: " + hitungTerlambat);
                     System.out.println("Jumlah Peminjaman Tepat Waktu: " + hitungTepatWaktu);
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
