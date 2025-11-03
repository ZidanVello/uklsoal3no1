import java.util.Scanner;

public class RekapNilaiRPL {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah siswa: ");
        int jumlahSiswa = input.nextInt();

        // Validasi agar jumlah siswa tidak nol atau negatif
        if (jumlahSiswa <= 0) {
            System.out.println("Jumlah siswa harus lebih dari 0!");
            return;
        }
        double totalNilai = 0;

        for (int i = 1; i <= jumlahSiswa; i++) {
            System.out.print("Masukkan nilai ujian siswa ke-" + i + ": ");
            double nilai = input.nextDouble();

            // Validasi nilai antara 0 - 100
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai harus antara 0 dan 100!");
                i--; // ulangi input untuk siswa ini
                continue;
            }
            totalNilai += nilai;
}
 double rataRata = totalNilai / jumlahSiswa;
  System.out.printf("Nilai Rata-rata : %.2f\n", rataRata);

        input.close();
}
}