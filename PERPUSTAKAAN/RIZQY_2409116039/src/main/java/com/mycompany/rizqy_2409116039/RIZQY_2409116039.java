package com.mycompany.rizqy_2409116039;

import java.util.ArrayList;
import java.util.Scanner;

// class buku
class Buku {
    private String judul;
    private String pengarang;
    private int tahunTerbit;
    private String isbn;
    private int jumlahStok;

    public Buku(String judul, String pengarang, int tahunTerbit, String isbn, int jumlahStok) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.tahunTerbit = tahunTerbit;
        this.isbn = isbn;
        this.jumlahStok = jumlahStok;
    }

    // getter dan setter
    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getPengarang() { return pengarang; }
    public void setPengarang(String pengarang) { this.pengarang = pengarang; }

    public int getTahunTerbit() { return tahunTerbit; }
    public void setTahunTerbit(int tahunTerbit) { this.tahunTerbit = tahunTerbit; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getJumlahStok() { return jumlahStok; }
    public void setJumlahStok(int jumlahStok) { this.jumlahStok = jumlahStok; }

    public void tampilkanInfo() {
        System.out.println("Judul       : " + judul);
        System.out.println("Pengarang   : " + pengarang);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println("ISBN        : " + isbn);
        System.out.println("Jumlah Stok : " + jumlahStok);
        System.out.println("-----------------------------");
    }
}

// class perpustakaan
class Perpustakaan {
    private ArrayList<Buku> daftarBuku = new ArrayList<>();

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
        System.out.println("Buku \"" + buku.getJudul() + "\" berhasil ditambahkan.\n");
    }

    public void tampilkanDaftarBuku() {
        if (daftarBuku.isEmpty()) {
            System.out.println("Tidak ada buku dalam perpustakaan.\n");
            return;
        }
        System.out.println("\nDaftar Buku di Perpustakaan:");
        for (Buku b : daftarBuku) {
            b.tampilkanInfo();
        }
    }

    public void updateStok(String judul, int stokBaru) {
        for (Buku b : daftarBuku) {
            if (b.getJudul().equalsIgnoreCase(judul)) {
                b.setJumlahStok(stokBaru);
                System.out.println("Stok buku \"" + judul + "\" berhasil diperbarui.\n");
                return;
            }
        }
        System.out.println("Buku \"" + judul + "\" tidak ditemukan.\n");
    }

    public void hapusBuku(String judul) {
        for (Buku b : daftarBuku) {
            if (b.getJudul().equalsIgnoreCase(judul)) {
                daftarBuku.remove(b);
                System.out.println("Buku \"" + judul + "\" berhasil dihapus.\n");
                return;
            }
        }
        System.out.println("Buku \"" + judul + "\" tidak ditemukan.\n");
    }

    public void cariBuku(String judul) {
        for (Buku b : daftarBuku) {
            if (b.getJudul().equalsIgnoreCase(judul)) {
                System.out.println("\nHasil pencarian:");
                b.tampilkanInfo();
                return;
            }
        }
        System.out.println("Buku \"" + judul + "\" tidak ditemukan.\n");
    }

    public boolean isEmpty() {
        return daftarBuku.isEmpty();
    }
}

public class RIZQY_2409116039 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Perpustakaan perpustakaan = new Perpustakaan();
        int pilihan;

        do {
            System.out.println("===== SISTEM PERPUSTAKAAN (CRUDS) =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampilkan Daftar Buku");
            System.out.println("3. Update Stok Buku");
            System.out.println("4. Hapus Buku");
            System.out.println("5. Cari Buku");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1: 
                    System.out.println("\n--- Tambah Buku ---");
                    perpustakaan.tampilkanDaftarBuku();

                    System.out.print("Judul: ");
                    String judul = sc.nextLine();
                    System.out.print("Pengarang: ");
                    String pengarang = sc.nextLine();
                    System.out.print("Tahun Terbit: ");
                    int tahun = sc.nextInt();
                    sc.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Jumlah Stok: ");
                    int stok = sc.nextInt();

                    Buku bukuBaru = new Buku(judul, pengarang, tahun, isbn, stok);
                    perpustakaan.tambahBuku(bukuBaru);
                    break;

                case 2:
                    System.out.println("\n--- Daftar Buku ---");
                    perpustakaan.tampilkanDaftarBuku();
                    break;

                case 3:
                    System.out.println("\n--- Update Stok Buku ---");
                    perpustakaan.tampilkanDaftarBuku();

                    if (!perpustakaan.isEmpty()) {
                        System.out.print("Masukkan judul buku yang ingin diupdate stok: ");
                        String judulUpdate = sc.nextLine();
                        System.out.print("Masukkan stok baru: ");
                        int stokBaru = sc.nextInt();
                        perpustakaan.updateStok(judulUpdate, stokBaru);
                    }
                    break;

                case 4:
                    System.out.println("\n--- Hapus Buku ---");
                    perpustakaan.tampilkanDaftarBuku();

                    if (!perpustakaan.isEmpty()) {
                        System.out.print("Masukkan judul buku yang ingin dihapus: ");
                        String judulHapus = sc.nextLine();
                        perpustakaan.hapusBuku(judulHapus);
                    }
                    break;

                case 5:
                    System.out.println("\n--- Cari Buku ---");
                    perpustakaan.tampilkanDaftarBuku();

                    if (!perpustakaan.isEmpty()) {
                        System.out.print("Masukkan judul buku yang ingin dicari: ");
                        String judulCari = sc.nextLine();
                        perpustakaan.cariBuku(judulCari);
                    }
                    break;

                case 0:
                    System.out.println("Terima kasih telah menggunakan sistem perpustakaan.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.\n");
            }
        } while (pilihan != 0);

        sc.close();
    }
}
