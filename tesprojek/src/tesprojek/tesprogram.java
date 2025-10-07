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
public class tesprogram {
 public static void main(String[] args) {
    	
        Scanner input = new Scanner(System.in);
    	
        System.out.print("Input Nama anda: ");
        String nama = input.nextLine();
        
        System.out.print("Input Tahun Lahir anda: ");
        int umur = input.nextInt();
        
        System.out.println("Nama Anda  " + nama);
        System.out.println("Umur anda  " + (2025 - umur));
        System.out.println("Selamat datang di projek  " + nama);

        // closing the scanner object
        input.close();
    }
    
}
