/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tesprojek;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class WriterExample {
    public static void main(String[] args) {
        try {
            Writer writer = new FileWriter("output.txt");

            String data = "Hello, King!";
            writer.write(data);

            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

