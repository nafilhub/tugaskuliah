/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tesprojek;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

public class ReaderExample {
    public static void main(String[] args) {
        try {
            Reader reader = new FileReader("input.txt");

            int data;
            while ((data = reader.read()) != -1) {
                // Lakukan sesuatu dengan data yang dibaca
                System.out.print((char) data);
            }

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
