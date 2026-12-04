package aplikasi;

import java.util.Scanner;
import hewan.Animal;
import hewan.Elang;
import hewan.Harimau;
import hewan.Naga;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah hewan: ");
        int jumlah = input.nextInt();

        for (int i = 1; i <= jumlah; i++) {
            System.out.println("\n===== HEWAN KE-" + i + " =====");
            System.out.println("1. Elang");
            System.out.println("2. Harimau");
            System.out.println("3. Naga");
            System.out.print("Pilih jenis: ");
            int pilihan = input.nextInt();

            Animal hewan;
            if (pilihan == 1) {
                hewan = new Elang();
            } else if (pilihan == 2) {
                hewan = new Harimau();
            } else if (pilihan == 3) {
                hewan = new Naga();
            } else {
                hewan = new Animal();
            }

            hewan.animalSound();
        }

        input.close();
    }
}