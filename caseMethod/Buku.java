package caseMethod;

public class Buku {
    String kodeBuku;
    String judul;
    int tahunTerbit;

    Buku (String kdBook, String jdoel, int tht) {
        kodeBuku = kdBook;
        judul = jdoel;
        tahunTerbit = tht;
    }

    void tampilBuku() {
        System.out.println("Kode Buku : " + kodeBuku + " | Judul Buku : " + judul + " | Tahun Terbit Buku : " + tahunTerbit);
    }
}