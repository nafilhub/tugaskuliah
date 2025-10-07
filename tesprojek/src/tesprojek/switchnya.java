/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tesprojek;

/**
 *
 * @author LENOVO
 */
import java.util.Scanner;

public class switchnya {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan angka yang muncul (1-5): ");
        int angka = scanner.nextInt();

        switch (angka) {
            case 1:
                System.out.println("Selamat, Anda mendapatkan Sepeda!");
                break;
            case 2:
                System.out.println("Selamat, Anda mendapatkan Bola Kaki!");
                break;
            case 3:
                System.out.println("Selamat, Anda mendapatkan Topi!");
                break;
            case 4:
                System.out.println("Selamat, Anda mendapatkan Tas Selempang!");
                break;
            case 5:
                System.out.println("Selamat, Anda mendapatkan Pulpen!");
                break;
            default:
                System.out.println("Anda kurang beruntung, tidak ada hadiah untuk angka tersebut.");
        }

        scanner.close();
    }
}
