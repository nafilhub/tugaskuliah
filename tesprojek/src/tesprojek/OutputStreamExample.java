/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tesprojek;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class OutputStreamExample {
    public static void main(String[] args) {
        try {
            OutputStream outputStream = new FileOutputStream("output.txt");

            String data = "Hello, World!";
            byte[] bytes = data.getBytes();

            outputStream.write(bytes);

            outputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
