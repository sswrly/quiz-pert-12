package Pertemuan_12.Soal_1;

public class Anjing extends Hewan {

    public Anjing(String nama) {
        super(nama);
    }

    @Override
    public String suara() {
        return "Guk-Guk!";
    }
}