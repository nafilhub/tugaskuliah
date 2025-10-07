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
/**
 *
 * @author LENOVO
 */
public class postfix1 {
    public static void main(String[] args) {
        // Nilai variabel
        int A = 5, B = 3, C = 10, D = 4;

        Stack<Integer> stack = new Stack<>();
        System.out.println("Notasi Infix: (A+B)*(C-D) ");
        // (A + B)
        stack.push(A); System.out.println("Push A = " + A);
        stack.push(B); System.out.println("Push B = " + B);
        int b = stack.pop(), a = stack.pop();
        int hasilAB = a + b;
        System.out.println("Pop " + a + " dan " + b + " -> (A+B) = " + hasilAB);
        stack.push(hasilAB);

        // (C - D)
        stack.push(C); System.out.println("Push C = " + C);
        stack.push(D); System.out.println("Push D = " + D);
        int d = stack.pop(), c = stack.pop();
        int hasilCD = c - d;
        System.out.println("Pop " + c + " dan " + d + " -> (C-D) = " + hasilCD);
        stack.push(hasilCD);

        // (A+B) * (C-D)
        int cd = stack.pop(), ab = stack.pop();
        int hasilAkhir = ab * cd;
        System.out.println("Pop " + ab + " dan " + cd + " -> (A+B)*(C-D) = " + hasilAkhir);
        stack.push(hasilAkhir);

        // Hasil akhir
        System.out.println("\n=== Hasil akhir ekspresi: " + hasilAkhir + " ===");

        // Notasi Postfix
        String postfix = "A B + C D - *";
        System.out.println("Notasi Postfix: " + postfix);
    }
}
