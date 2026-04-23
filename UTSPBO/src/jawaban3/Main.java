package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Lotre papan = new Lotre();
        boolean gameOver = false;

        System.out.println("Selamat datang di GilaGosok");
        papan.displayBoard();

        // Loop permainan kalau belum game over
        while (!gameOver) {
            System.out.print("\nMasukkan tebakanmu (baris dan kolom) dimulai dari 0-4: ");
            int baris = sc.nextInt();
            int kolom  = sc.nextInt();

            // Validasi input
            if (baris < 0 || baris >= 4 || kolom < 0 || kolom >= 5) {
                System.out.println("Input ngga valid. Baris 0-3, Kolom 0-4.");
                continue;
            }

            boolean aman = papan.guess(baris, kolom);

            if (!aman) {
                // Pemain kena bom
                System.out.println("DUAR! Kena bom rek, Inallilahi.");
                papan.displayBoard();
                gameOver = true;
            } else {
                System.out.println("Aman cuy alhamdulillah");
                papan.displayBoard();

                // Cek apakah semua kotak aman sudah dibuka
                if (papan.isGameOver()) {
                    System.out.println("GG kamu menang");
                    gameOver = true;
                }
            }
        }

        sc.close();
    }
}