/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tesprojek;

public class Example {
    // Variabel
    private int number;
    private String text;
    private char character;

    // Constructor
    public Example(int number, String text, char character) {
        this.number = number;
        this.text = text;
        this.character = character;
    }

    // Metode void static
    public static void staticVoidMethod() {
        System.out.println("Ini adalah metode void static.");
    }

    // Metode void non-static
    public void nonStaticVoidMethod() {
        System.out.println("Ini adalah metode void non-static.");
    }

    // Metode dengan nilai kembali static (tanpa parameter)
    public static int staticMethodWithReturnValue() {
        return 42;
    }

    // Metode dengan nilai kembali non-static (tanpa parameter)
    public int nonStaticMethodWithReturnValue() {
        return number;
    }

    // Metode dengan nilai kembali static (dengan 1 parameter)
    public static String staticMethodWithReturnValueAndParameter(int num) {
        return "Nilai parameter adalah: " + num;
    }

    // Metode dengan nilai kembali non-static (dengan 1 parameter)
    public String nonStaticMethodWithReturnValueAndParameter(String str) {
        return "String parameter adalah: " + str;
    }

    // Metode dengan nilai kembali static (dengan 2 parameter)
    public static char staticMethodWithTwoParameters(int num, char ch) {
        return (char) (ch + num);
    }

    // Metode dengan nilai kembali non-static (dengan 2 parameter)
    public char nonStaticMethodWithTwoParameters(int num, char ch) {
        return (char) (ch + num);
    }

    public static void main(String[] args) {
        Example.staticVoidMethod();

        Example obj = new Example(10, "Hello", 'A');
        obj.nonStaticVoidMethod();

        System.out.println("Nilai kembali dari metode static tanpa parameter: " + Example.staticMethodWithReturnValue());
        System.out.println("Nilai kembali dari metode non-static tanpa parameter: " + obj.nonStaticMethodWithReturnValue());

        System.out.println("Nilai kembali dari metode static dengan parameter: " + Example.staticMethodWithReturnValueAndParameter(5));
        System.out.println("Nilai kembali dari metode non-static dengan parameter: " + obj.nonStaticMethodWithReturnValueAndParameter("World"));

        System.out.println("Nilai kembali dari metode static dengan dua parameter: " + Example.staticMethodWithTwoParameters(3, 'X'));
        System.out.println("Nilai kembali dari metode non-static dengan dua parameter: " + obj.nonStaticMethodWithTwoParameters(2, 'Y'));
    }
}

