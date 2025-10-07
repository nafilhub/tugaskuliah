/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package kelompok7;

/**
 *
 * @author LENOVO
 */
import java.util.Stack;
    
public class Kelompok7 {
   public static void main(String[] args) {
        // Nilai variabel
        int A = 5, B = 3, Z = 10, X = 2, P = 9, R = 4;

        Stack<Integer> stack = new Stack<>();
         System.out.println("Notasi Infix: ((A+B)*(Z-X))/(P-R)");
        // (A + B)
        stack.push(A); System.out.println("Push A = " + A);
        stack.push(B); System.out.println("Push B = " + B);
        int b = stack.pop(), a = stack.pop();
        int hasilAB = a + b;
        System.out.println("Pop " + a + " dan " + b + " -> (A+B) = " + hasilAB);
        stack.push(hasilAB);

        // (Z - X)
        stack.push(Z); System.out.println("Push Z = " + Z);
        stack.push(X); System.out.println("Push X = " + X);
        int x = stack.pop(), z = stack.pop();
        int hasilZX = z - x;
        System.out.println("Pop " + z + " dan " + x + " -> (Z-X) = " + hasilZX);
        stack.push(hasilZX);

        // (A+B) * (Z-X)
        int zx = stack.pop(), ab = stack.pop();
        int kali = ab * zx;
        System.out.println("Pop " + ab + " dan " + zx + " -> (A+B)*(Z-X) = " + kali);
        stack.push(kali);

        // (P - R)
        stack.push(P); System.out.println("Push P = " + P);
        stack.push(R); System.out.println("Push R = " + R);
        int r = stack.pop(), p = stack.pop();
        int hasilPR = p - r;
        System.out.println("Pop " + p + " dan " + r + " -> (P-R) = " + hasilPR);
        stack.push(hasilPR);

        // ((A+B)*(Z-X)) / (P-R)
        int pembagi = stack.pop(), pembilang = stack.pop();
        int hasil = pembilang / pembagi;
        System.out.println("Pop " + pembilang + " dan " + pembagi + " -> / = " + hasil);
        stack.push(hasil);

        System.out.println("\n=== Hasil akhir ekspresi: " + hasil + " ===");
        String prefix = "/ * + A B - Z X - P R";
        System.out.println("Notasi Prefix: " + prefix);
        String postfix = "A B + Z X - * P R - /";
        System.out.println("Notasi Postfix: " + prefix);
    } 
}
