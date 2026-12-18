package Pertemuan_12.Soal_2;

public class Mobil extends Kendaraan {

    public Mobil() {
        super("Mobil", 10000);
    }

    @Override
    public int hitungTarif(int jam) {
        return getTarif() * jam;
    }
}