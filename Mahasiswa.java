import java.util.ArrayList;

public class Mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<Buku> daftarBuku;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.daftarBuku = new ArrayList<>();
    }

    public void pinjam(Buku buku) {
        daftarBuku.add(buku);
    }

    public void cetakData() {
        System.out.println("======================================================");
        System.out.println("Nim   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("----------------------------------------------------------------------------------------");
        System.out.printf("| %-2s | %-30s | %-50s |\n", "No", "ISBN", "Judul Buku");
        System.out.println("----------------------------------------------------------------------------------------");

        int no = 1;
        for (Buku buku : daftarBuku) {
            System.out.printf("| %-2d | %-30s | %-50s |\n", no, buku.getIsbn(), buku.getJudul());
            no++;
        }

        System.out.println("----------------------------------------------------------------------------------------");
    }
}
