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
public class Condition {
    public static void main(String[] args){
        boolean a,b;
        a = true;
        b = false;
        System.out.println("a && b =" + (a&&b));
        System.out.println("a || b =" + (a||b));
        System.out.println("! a && b =" + !(a&&b));
        System.out.println("a ^ b =" + (a^b));
        System.out.println("a & b =" + (a&b));
    
        int x = 5, y = 10;
        System.out.println("x > y =" + (x>y));
        System.out.println("x < y =" + (x<y));
        System.out.println("x >= y =" + (x>=y));
        System.out.println("x <= y =" + (x<=y));
        System.out.println("x == y =" + (x==y));
    
        String g = "abc", h = "ab";
        //System.out.println("g equals a =" + a.equals(b));
        int angka=5;
        int sisa = angka%2;
        if (sisa==0){
            System.out.println("Bilangan Genap");
        }
        else{
            System.out.println("Bilangan Ganjil");
        }
        
   
    int nilai= 90; 
    char huruf;

    if (nilai >= 80 && nilai <= 100) {
        huruf = 'A';
    } else if (nilai >= 70 && nilai < 80) {
        huruf = 'B';
    } else if (nilai >= 60 && nilai < 70) {
        huruf = 'C';
    } else {
        huruf = 'D'; // atau sesuai kebijakan, misalnya 'E' atau 'F'
    }

    //return huruf;


            
    }
    
}