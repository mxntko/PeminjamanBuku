import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("APLIKASI PEMINJAMAN BUKU");
        System.out.println("=========================");

        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();
        
        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        String lagi;
        do {
            System.out.println("\n-- INPUT BUKU --");
            System.out.print("ISBN: ");
            String isbn = input.nextLine();
            
            System.out.print("Judul: ");
            String judul = input.nextLine();

            Buku bukuBaru = new Buku(isbn, judul);
            mhs.pinjam(bukuBaru);
            
            System.out.print("Tambah buku lagi? (y/t): ");
            lagi = input.nextLine();
            
        } while(lagi.equals("y") || lagi.equals("Y"));

        System.out.println("\n\nHASIL PEMINJAMAN:");
        mhs.cetakData();
        
        input.close();
    }
}