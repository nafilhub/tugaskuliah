/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author LENOVO
 */
public class TriangleChar {

    public static void main(String[] args){
        int height = 6;
        char fillChar = 'B';
        char borderChar = '#';

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < (2 * height - 1); j++) {
                if (j >= i && j < (2 * height - 1 - i)) {
                    if (i == 0 || j == i || j == (2 * height - 2 - i)) {
                        System.out.print(borderChar + " ");
                    } else {
                        System.out.print(fillChar + " ");
                    }
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

   
}
