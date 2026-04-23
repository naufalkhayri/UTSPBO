package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalKendaraan = 0;
        double totalBiaya = 0;
        String lanjut;

        System.out.println("Selamat datang di SiPalingParkir ");

        // ini ngeloop kalau user mau menambahkan kendaraan lain
        do {
            //Menginput tipe kendaraan
            System.out.print("\nMasukkan Tipe Kendaraan (Mobil/Motor/Truk):  ");
            String jenis = sc.nextLine();

            Kendaraan kendaraan = new Kendaraan(jenis);
            double biaya;

            //pilih cara input durasi
            System.out.print("Masukkan Durasi (Manual/Time): ");
            String cara = sc.nextLine();

            if (cara.equalsIgnoreCase("Manual")) {
                System.out.print("Masukkan Durasi (Cth 5 (5 jam) ): ");
                int jam = sc.nextInt();
                sc.nextLine();
                biaya = kendaraan.hitungBiaya(jam);
            } else {

                //input jam masuk dan jam keluar
                System.out.print("waktu Masuk  : ");
                int masuk = sc.nextInt();
                System.out.print("Waktu Keluar   : ");
                int keluar = sc.nextInt();
                sc.nextLine();
                biaya = kendaraan.hitungBiaya(masuk, keluar);
            }

            //ringkasan per kendaraan
            kendaraan.tampilkanRingkasan(biaya);

            totalKendaraan++;
            totalBiaya += biaya;

            System.out.print("\nMasukkan kendaraan lain? (y/n): ");
            lanjut = sc.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));

        // Tampilkan ringkasan akhir setelah semua kendaraan selesai
        System.out.println("\nHasil: ");
        System.out.println("Total Kendaraan       : " + totalKendaraan);
        System.out.println("Total Biaya Parki : " + totalBiaya);
        System.out.println("Tenkgyuu");

        sc.close();
    }
}