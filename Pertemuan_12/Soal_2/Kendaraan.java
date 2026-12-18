package Pertemuan_12.Soal_2;

public class Kendaraan {
    private String kendaraan;
    private int tarif;

    public Kendaraan(String kendaraan, int tarif) {
        this.kendaraan = kendaraan;
        this.tarif = tarif;
    }

    public String getKendaraan() {
        return kendaraan;
    }

    public int getTarif() {
        return tarif;
    }

    public int hitungTarif(int jam) {
        return 0;
    }
}