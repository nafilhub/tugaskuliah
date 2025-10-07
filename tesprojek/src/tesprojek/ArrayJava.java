/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author LENOVO
 */
package tesprojek;
public class ArrayJava {
    int[] data;
    int[] nilai = new int[5];
    char[] nilaiHuruf = {'A','B','C','D','E'};
    
    public ArrayJava(){
    data = new int[10];
//    nilai[0] = 10;
//    nilai[1] = 20;
//    nilai[2] = 30;
//    nilai[3] = 40;
//    nilai[4] = 50;
//  

 int j = 0;
 while (j<5){
     nilai [j] = (j+1) * 10;
     j++;
 } 
 
//    System.out.println("Nilai Huruf ke -0" + nilaiHuruf[0]);
//    System.out.println("Nilai Huruf ke -1" + nilaiHuruf[1]);
//    System.out.println("Nilai Huruf ke -2" + nilaiHuruf[2]);
//    System.out.println("Nilai Huruf ke -3" + nilaiHuruf[3]);
//    System.out.println("Nilai Huruf ke -4" + nilaiHuruf[4]);
//    
int k = 0;
do {
    System.out.println("Nilai Huruf ke -" + k + ":" + nilai[k]);
    k++;
} while (k< nilai.length);
    

    for(int i=0; i < data.length; i++){
        data[i] = (i+1) * 10;
        System.out.println("data ke" + (i+1) + ":" + data[i]);
    }
    
    
    }
     public static void main(String[] args) {
     ArrayJava Array = new ArrayJava();
     }
}