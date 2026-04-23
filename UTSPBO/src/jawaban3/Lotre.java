package jawaban3;

import java.util.Random;

// Kelas papan lotre gosok 4x5
public class Lotre {
    char[][] board;      //  tampilan: '*', 'O', 'X'
    boolean[][] revealed; // cek apakah kotak sudah dibuka
    int[][] data;         // 0 = aman, 1 = bom

    static final int BARIS = 4;
    static final int KOLOM = 5;
    static final int JUMLAH_BOM = 2;

    public Lotre() {
        board    = new char[BARIS][KOLOM];
        revealed = new boolean[BARIS][KOLOM];
        data     = new int[BARIS][KOLOM];
        generateBoard();
    }

    // membuat papan baru dengan 2 bom di posisi yang random
    public void generateBoard() {
        Random rand = new Random();
        int bomDiletakkan = 0;

        // Reset semua kotak ke kondisi awal
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                board[i][j]    = '*';
                revealed[i][j] = false;
                data[i][j]     = 0;
            }
        }

        // Menampilkan 2 bom di posisi acak tanpa ada yang double/duplikat
        while (bomDiletakkan < JUMLAH_BOM) {
            int r = rand.nextInt(BARIS);
            int c = rand.nextInt(KOLOM);
            if (data[r][c] == 0) {
                data[r][c] = 1;
                bomDiletakkan++;
            }
        }
    }

    // Menampilkan papan ke layar
    public void displayBoard() {
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                System.out.print(board[i][j]);
                if (j < KOLOM - 1) System.out.print(" ");
            }
            System.out.println();
        }
    }

    // mengecek tebakan. false jika kena bom
    public boolean guess(int row, int col) {
        // Cek apakah kotak sudah dibuka sebelumnya
        if (revealed[row][col]) {
            System.out.println("Kotak sudah dibuka");
            return true;
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) {
            // terkena bom, reveal semua kotak
            board[row][col] = 'X';
            ungkapSemua();
            return false;
        } else {
            board[row][col] = 'O';
            return true;
        }
    }

    // Membuka semua kotak (saat game sudah selesai)
    private void ungkapSemua() {
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                if (!revealed[i][j]) {
                    board[i][j] = (data[i][j] == 1) ? '*' : 'O';
                    revealed[i][j] = true;
                }
            }
        }
    }

    // Cek apakah game sudah selesai
    public boolean isGameOver() {
        int amanTerbuka = 0;
        int totalAman   = BARIS * KOLOM - JUMLAH_BOM;

        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                if (revealed[i][j] && data[i][j] == 0) {
                    amanTerbuka++;
                }
            }
        }

        return amanTerbuka == totalAman;
    }
}