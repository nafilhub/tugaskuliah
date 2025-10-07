package tesprojek;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan umur Anda: ");
        int umur = scanner.nextInt();

        if (umur < 17) {
            System.out.println("Anda tidak boleh masuk ruangan.");
        } else if (umur >= 17) {
            System.out.println("Anda boleh memasuki ruangan.");
        }

        scanner.close();
    }
}
