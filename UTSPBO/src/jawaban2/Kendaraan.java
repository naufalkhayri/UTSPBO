package jawaban2;

//kelas kelas kendaraan
public class Kendaraan {
    String jenis;
    int durasi;

    //tarif perjam sesuai tipe kendaraan
    static final int TARIF_MOTOR = 2000;
    static final int TARIF_MOBIL = 5000;
    static final int TARIF_TRUK  = 10000;

    //constructor kendaraan
    public Kendaraan(String jenis) {
        this.jenis = jenis;
    }

    //overload : durasi diinput dalam jam
    public double hitungBiaya(int durasi) {
        this.durasi = durasi;
        return kalkulasiBiaya();
    }

    //overload : durasi dihitung dari jam masuk dan jam keluar
    public double hitungBiaya(int jamMasuk, int jamKeluar) {
        this.durasi = jamKeluar - jamMasuk;
        return kalkulasiBiaya();
    }

    //menghitung total biaya dari jenis kendaraan dan durasi parkir
    private double kalkulasiBiaya() {
        int tarif;

        //tentukan tarif berdasarkan tipe kendaraan
        switch (jenis.toLowerCase()) {
            case "motor": tarif = TARIF_MOTOR; break;
            case "mobil": tarif = TARIF_MOBIL; break;
            case "truk":  tarif = TARIF_TRUK;  break;
            default:      tarif = TARIF_MOTOR; break;
        }

        double total = tarif * durasi;

        //diskon kalau durasi parkir lebih dari 5 jam
        if (durasi > 5) {
            total *= 0.9;
        }

        return total;
    }

    //Ringkasan parkir dari kendaraannya
    public void tampilkanRingkasan(double biaya) {
        System.out.println("Vehicle Type   : " + jenis);
        System.out.println("Parking Time   : " + durasi + " hour(s)");
        System.out.println("Total Fee      : Rp" + biaya);
    }
}