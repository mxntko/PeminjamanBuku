import java.util.ArrayList;

public class Mahasiswa {
    public String nim;
    public String nama;
    public ArrayList<Buku> bukuPinjaman;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.bukuPinjaman = new ArrayList<>();
    }

    public void pinjam(Buku buku) {
        bukuPinjaman.add(buku);
    }

    public void cetakData() {
        System.out.println("======================================================");
        System.out.println("Nim\t: " + nim);
        System.out.println("Nama\t: " + nama);
        System.out.println("----------------------------------------------------------------------------------------");
        System.out.println("| No | Isbn                                    | Judul                              |");
        System.out.println("----------------------------------------------------------------------------------------");
        
        for(int i = 0; i < bukuPinjaman.size(); i++) {
            Buku buku = bukuPinjaman.get(i);
            System.out.printf("| %-2d | %-40s | %-50s |\n", 
                (i + 1), buku.isbn, buku.judul);
        }
        
        System.out.println("----------------------------------------------------------------------------------------");
    }
}