package jawaban1;

    //kelas kelas karyawan
public class Karyawan {
    String id;
    String nama;
    String posisi;
    double gaji;

    //constructor untuk bikin objek karyawan
    public Karyawan(String id, String nama, String posisi, double gaji) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        this.gaji = gaji;
    }

    //tampilkan info" si karyawan
    public void tampilkan() {
        System.out.println("ID: " + id + ", Nama: " + nama +
                ", Posisi: " + posisi + ", Gaji: Rp" + (long) gaji);
    }
}