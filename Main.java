import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data mahasiswa
        System.out.print("Masukkan NIM   : ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama  : ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        System.out.println("\nMasukkan data buku yang dipinjam.");
        System.out.println("Ketik 'selesai' pada ISBN untuk berhenti.\n");

        while (true) {
            System.out.print("ISBN Buku : ");
            String isbn = input.nextLine();

            if (isbn.equalsIgnoreCase("selesai")) {
                break;
            }

            System.out.print("Judul Buku : ");
            String judul = input.nextLine();

            Buku buku = new Buku(isbn, judul);
            mhs.pinjam(buku);

            System.out.println("Buku berhasil ditambahkan!\n");
        }

        System.out.println("\n\nDATA PEMINJAMAN:");
        mhs.cetakData();
    }
}
