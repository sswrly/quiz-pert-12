package Pertemuan_12.Soal_2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner put = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");
                System.out.print("Apa jenis kendaraanmu : ");

                int pilihan = put.nextInt();

                Kendaraan k;

                if (pilihan == 1) {
                    k = new Motor();
                } else if (pilihan == 2) {
                    k = new Mobil();
                } else if (pilihan == 3) {
                    k = new Bus();
                } else {
                    throw new IllegalArgumentException(
                        "Pilihan kendaraan yang anda mau tidak tersedia."
                    );
                }

                System.out.print("Masukkan berapa lama anda parkir : ");
                int jam = put.nextInt();

                if (jam <= 0) {
                    throw new IllegalArgumentException(
                        "Berapa lama anda parkir harus lebih dari 0."
                    );
                }

                System.out.println("\n===== STRUK PARKIR =====");
                System.out.println("Jenis kendaraan : " + k.getKendaraan());
                System.out.println("Tarif per jam : Rp " + k.getTarif());
                System.out.println("Berapa lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp " + k.hitungTarif(jam));
                System.out.println("=========================");

                break;

            } catch (InputMismatchException e) {
                System.out.println("Input kamu harus berupa angka.");
                put.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());

            } finally {
                System.out.println(
                    "\nProses sistem parkir selesai, terima kasih telah menggunakan layanan kami."
                );
            }

            System.out.println("Silakan masukkan kembali data.\n");
        }

        put.close();
    }
}