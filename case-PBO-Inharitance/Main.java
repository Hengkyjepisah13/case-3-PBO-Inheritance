import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        NilaiMahasiswa mhs = new NilaiMahasiswa();

        System.out.print("Masukkan NIM   : ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama  : ");
        String nama = input.nextLine();

        System.out.print("Masukkan Nilai : ");
        int nilai = input.nextInt();

        mhs.setDataMahasiswa(nim, nama);
        mhs.setNilai(nilai);
        mhs.hitungGrade();

        System.out.println("\n===== HASIL =====");
        mhs.tampilHasil();
    }
}