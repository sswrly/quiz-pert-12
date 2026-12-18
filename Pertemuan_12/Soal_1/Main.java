package Pertemuan_12.Soal_1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner put = new Scanner(System.in);

        System.out.println("1. Kucing");
        System.out.println("2. Anjing");
        System.out.print("Masukkan pilihanmu : ");

        try {
            int pilihan = put.nextInt();

            Hewan h = null;

            if (pilihan == 1) {
                h = new Kucing("Kucing");
            } else if (pilihan == 2) {
                h = new Anjing("Anjing");
            }

            if (h == null) {
                System.out.println("Pilihan hewan tidak tersedia dimenu.");
            } else {
                System.out.println("Hewan yang kamu dipilih : " + h.getNama());
                System.out.println("Suara hewan : " + h.suara());
            }

        } catch (InputMismatchException e) {
            System.out.println("Inputanmu salah kawan, harus berupa angka!");
        }

        put.close();
    }
}