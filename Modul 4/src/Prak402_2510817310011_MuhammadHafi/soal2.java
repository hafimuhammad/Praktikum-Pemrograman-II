package Prak402_2510817310011_MuhammadHafi;

import java.util.Scanner;

public class soal2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Pilih jenis hewan yang ingin diinputkan:");
        System.out.println("1 = Kucing");
        System.out.println("2 = Anjing");
        System.out.print("Masukkan pilihan: ");
        int pilihan = scanner.nextInt();
        scanner.nextLine();

        switch (pilihan) {
            case 1:
                System.out.print("Nama hewan peliharaan: ");
                String namaKucing = scanner.nextLine();
                System.out.print("Ras: ");
                String rasKucing = scanner.nextLine();
                System.out.print("Warna Bulu: ");
                String warnaBuluKucing = scanner.nextLine();

                Kucing kucing = new Kucing(rasKucing, namaKucing, warnaBuluKucing);
                System.out.println("\nOutput");
                kucing.displayDetailKucing();
                break;

            case 2:
                System.out.print("Nama hewan peliharaan: ");
                String namaAnjing = scanner.nextLine();
                System.out.print("Ras: ");
                String rasAnjing = scanner.nextLine();
                System.out.print("Warna Bulu: ");
                String warnaBuluAnjing = scanner.nextLine();
                System.out.print("Kemampuan : ");
                String inputKemampuan = scanner.nextLine();

                String[] kemampuan = inputKemampuan.split(",\\*");
                Anjing anjing = new Anjing(namaAnjing, rasAnjing, warnaBuluAnjing, kemampuan);
                System.out.println("\nOutput");
                anjing.displayDetailAnjing();
                break;

            default:
                System.out.println("Pilihan tidak valid.");
                break;
        }

        scanner.close();
    }
}