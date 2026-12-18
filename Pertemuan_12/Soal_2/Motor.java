package Pertemuan_12.Soal_2;

public class Motor extends Kendaraan {

    public Motor() {
        super("Motor", 5000);
    }

    @Override
    public int hitungTarif(int jam) {
        return getTarif() * jam;
    }
}