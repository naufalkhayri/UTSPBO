package jawaban1;

import java.util.ArrayList;

// Kelas yang mengelola daftar karyawan dalam perusahaan
public class Perusahaan {
    ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();

    // Mencari karyawan dari ID,  null kalau tidak ditemukan
    public Karyawan cariById(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.id.equals(id)) return k;
        }
        return null;
    }

    // Menambah karyawan baru, ngecek jika IDnya duplikat dan gajinya  negatif
    public void tambahKaryawan(String id, String nama, String posisi, double gaji) {
        if (cariById(id) != null) {
            System.out.println("Gagal: ID " + id + " sudah ada.");
            return;
        }
        if (gaji < 0) {
            System.out.println("Gagal: Gaji tidak boleh negatif.");
            return;
        }
        daftarKaryawan.add(new Karyawan(id, nama, posisi, gaji));
        System.out.println("Karyawan berhasil ditambahkan.");
    }

    // Menghapus karyawan berdasarkan IDnya
    public void hapusKaryawan(String id) {
        Karyawan k = cariById(id);
        if (k == null) {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
            return;
        }
        daftarKaryawan.remove(k);
        System.out.println("Karyawan berhasil dihapus.");
    }

    // Mengubah posisi karyawan berdasarkan IDnya
    public void ubahPosisi(String id, String posisiBaru) {
        Karyawan k = cariById(id);
        if (k == null) {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
            return;
        }
        k.posisi = posisiBaru;
        System.out.println("Posisi berhasil diubah.");
    }

    // Mengubah gaji karyawan berdasarkan IDnya
    public void ubahGaji(String id, double gajiBaru) {
        Karyawan k = cariById(id);
        if (k == null) {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
            return;
        }
        if (gajiBaru < 0) {
            System.out.println("Gagal: Gaji tidak boleh negatif.");
            return;
        }
        k.gaji = gajiBaru;
        System.out.println("Gaji berhasil diubah.");
    }

    // Menampilkan seluruh karyawan yang terdaftar
    public void tampilkanSemua() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada karyawan.");
            return;
        }
        for (Karyawan k : daftarKaryawan) {
            k.tampilkan();
        }
    }
}