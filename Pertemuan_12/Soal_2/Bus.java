package Pertemuan_12.Soal_2;

public class Bus extends Kendaraan {

    public Bus() {
        super("Bus", 25000);
    }

    @Override
    public int hitungTarif(int jam) {
        return getTarif() * jam;
    }
}