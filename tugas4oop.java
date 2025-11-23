import java.util.ArrayList;
import java.util.Scanner;

public class tugas4oop {

    static class Buku {
        String isbn;
        String judul;

        Buku(String isbn, String judul) {
            this.isbn = isbn;
            this.judul = judul;
        }
    }

    static class Mahasiswa {
        String nim;
        String nama;
        ArrayList<Buku> daftarBuku = new ArrayList<>();

        Mahasiswa(String nim, String nama) {
            this.nim = nim;
            this.nama = nama;
        }

        void pinjam(Buku buku) {
            daftarBuku.add(buku);
        }

        void cetakData() {
            System.out.println("======================================================");
            System.out.println("NIM   : " + nim);
            System.out.println("Nama  : " + nama);
            System.out.println("----------------------------------------------------------------------------------------");
            System.out.printf("| %-2s | %-30s | %-50s |\n", "No", "ISBN", "Judul Buku");
            System.out.println("----------------------------------------------------------------------------------------");

            for (int i = 0; i < daftarBuku.size(); i++) {
                Buku b = daftarBuku.get(i);
                System.out.printf("| %-2d | %-30s | %-50s |\n", (i + 1), b.isbn, b.judul);
            }

            System.out.println("----------------------------------------------------------------------------------------");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM   : ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama  : ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        System.out.println("\nMasukkan data buku yang dipinjam (ketik 'selesai' untuk berhenti).");

        while (true) {
            System.out.print("\nISBN Buku : ");
            String isbn = input.nextLine();

            if (isbn.equalsIgnoreCase("selesai")) break;

            System.out.print("Judul Buku : ");
            String judul = input.nextLine();

            mhs.pinjam(new Buku(isbn, judul));
            System.out.println("Buku ditambahkan!");
        }

        System.out.println("\nDATA PEMINJAMAN:");
        mhs.cetakData();

        input.close();
    }
}
