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

public class soal2 {
    public static void main(String[] args) {
        // Nilai variabel
        int A = 2, B = 3, C = 4, D = 2, E = 5;

        Stack<Integer> stack = new Stack<>();
        System.out.println("Notasi Infix: A+B*(C^D-E)");
        // C ^ D
        stack.push(C); System.out.println("Push C = " + C);
        stack.push(D); System.out.println("Push D = " + D);
        int d = stack.pop(), c = stack.pop();
        int hasilCD = (int)Math.pow(c, d);
        System.out.println("Pop " + c + " dan " + d + " -> (C^D) = " + hasilCD);
        stack.push(hasilCD);

        // (C^D - E)
        stack.push(E); System.out.println("Push E = " + E);
        int e = stack.pop(), cd = stack.pop();
        int hasilCDE = cd - e;
        System.out.println("Pop " + cd + " dan " + e + " -> (C^D - E) = " + hasilCDE);
        stack.push(hasilCDE);

        // B * (C^D - E)
        stack.push(B); System.out.println("Push B = " + B);
        int cde = stack.pop(), b = stack.pop();
        int hasilB = b * cde;
        System.out.println("Pop " + b + " dan " + cde + " -> B*(C^D - E) = " + hasilB);
        stack.push(hasilB);

        // A + (B * (C^D - E))
        stack.push(A); System.out.println("Push A = " + A);
        int bcx = stack.pop(), a = stack.pop();
        int hasilAkhir = a + bcx;
        System.out.println("Pop " + a + " dan " + bcx + " -> A + (B*(C^D - E)) = " + hasilAkhir);
        stack.push(hasilAkhir);

        // Cetak hasil akhir
        System.out.println("\n=== Hasil akhir ekspresi: " + hasilAkhir + " ===");

        // Cetak notasi prefix
        String prefix = "+ A * B - ^ C D E";
        String postfix = "A B C D ^ E - * +";
        System.out.println("Notasi Prefix: " + prefix);
        System.out.println("Notasi Postfix: " + postfix);
    }
}