package Pertemuan_12.Soal_1;

public class Hewan {
    private String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public String suara() {
        return "apa nama hewannya?";
    }
}