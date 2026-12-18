package Pertemuan_12.Soal_1;

public class Kucing extends Hewan {

    public Kucing(String nama) {
        super(nama);
    }

    @Override
    public String suara() {
        return "Meow-Meow!";
    }
}