package caseMethod;

public class Mahasiswa05 {
    String nim;
    String nama;
    String prodi;

    Mahasiswa05 (String nims, String namas, String prodis) {
        nim = nims;
        nama = namas;
        prodi = prodis;
    }

    void tampilMahasiswa() {
        System.out.println("NIM : " + nim + " | Nama : " + nama + " | Prodi : " + prodi);
    }
}
