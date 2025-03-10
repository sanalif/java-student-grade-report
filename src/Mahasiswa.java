
import java.util.Scanner;

public class Mahasiswa {
    public static void main(String[] args) {
        Scanner mhs = new Scanner(System.in);

        System.out.print("Masukan Nama Mahasiswa: ");
        String name = mhs.nextLine();

        System.out.print("Masukan NIM Mahasiswa: ");
        String nim = mhs.nextLine();

        System.out.print("Masukan Usia Mahasiswa: ");
        int age = mhs.nextInt();

        System.out.print("Masukan Jumlah Mata Kuliah yang diambil: ");
        int jumlahMatkul = mhs.nextInt();

        double total = 0;

        for (int i = 1; i <= jumlahMatkul; i++) {
            System.out.print("Nilai mata kuliah ke-" + i + ": ");
            total += mhs.nextInt();
        }

        double rate = total / jumlahMatkul;
        
        double IPK;

        if (rate >= 85) IPK = 4.0;
        else if (rate >= 80) IPK = 3.7;
        else if (rate >= 75) IPK = 3.3;
        else if (rate >= 70) IPK = 3.0;
        else if (rate >= 65) IPK = 2.7;
        else if (rate >= 60) IPK = 2.3;
        else if (rate >= 55) IPK = 2.0;
        else if (rate >= 50) IPK = 1.0;
        else IPK = 0.0;

        if (age > 22) {
            System.out.println("\nMahasiswa Berusia lebih dari 22 tahun.");
        }
        if (IPK >= 3.5 && jumlahMatkul > 4) {
            System.out.println("\nIPK mahasiswa lebih dari atau sama dengan 3.5 DAN jumlah mata kuliah lebih dari 4.");
        }
        if (IPK < 2.5 || jumlahMatkul < 4) {
            System.out.println("\nIPK mahasiswa kurang dari 2.5 ATAU jumlah mata kuliah kurang dari 4.");
        }

        int nomorAntrian = (int) (Math.random() * 100) + 1;

        System.out.println("\n=== Laporan Akademik Mahasiswa ===");
        System.out.println("Nama                 : " + name);
        System.out.println("NIM                  : " + nim);
        System.out.println("Usia                 : " + age + " tahun");
        System.out.println("Jumlah Mata Kuliah   : " + jumlahMatkul);
        System.out.println("Rata-rata            : " + rate);
        System.out.println("IPK                  : " + IPK);
        System.out.println("No. Antrian Akademik : " + nomorAntrian);
        System.out.println("==================================");

        mhs.close();
    }
}
