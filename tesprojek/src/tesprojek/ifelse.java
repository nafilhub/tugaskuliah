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

public class ifelse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan umur Anda: ");
        int umur = scanner.nextInt();

        if (umur < 17) {
            System.out.println("Anda tidak boleh masuk ruangan.");
        } else if (umur >= 17) {
            System.out.println("Anda boleh memasuki ruangan.");
        }

        scanner.close();
    }
}

