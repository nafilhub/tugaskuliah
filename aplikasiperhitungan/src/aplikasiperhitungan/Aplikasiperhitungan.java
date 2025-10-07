package aplikasiperhitungan;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Aplikasiperhitungan extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Aplikasi Perhitungan Bangun Datar");

        // ComboBox pilihan bangun datar
        ComboBox<String> comboBangun = new ComboBox<>();
        comboBangun.getItems().addAll("Persegi Panjang", "Segitiga", "Lingkaran");
        comboBangun.setValue("Persegi Panjang");

        // Input field
        TextField input1 = new TextField(); input1.setPromptText("Masukkan panjang / alas / jari-jari");
        TextField input2 = new TextField(); input2.setPromptText("Masukkan lebar / tinggi (jika perlu)");
        Label hasilLabel = new Label("Hasil akan muncul di sini");

        // Tombol Hitung
        Button btnHitung = new Button("Hitung");

        btnHitung.setOnAction(e -> {
            String bangun = comboBangun.getValue();
            try {
                double a = Double.parseDouble(input1.getText());
                double b = input2.getText().isEmpty() ? 0 : Double.parseDouble(input2.getText());
                double luas = 0, keliling = 0;

                switch (bangun) {
                    case "Persegi Panjang":
                        luas = a * b;
                        keliling = 2 * (a + b);
                        break;
                    case "Segitiga":
                        luas = 0.5 * a * b;
                        keliling = a + b + Math.sqrt(a*a + b*b); // asumsi segitiga siku-siku
                        break;
                    case "Lingkaran":
                        luas = Math.PI * a * a;
                        keliling = 2 * Math.PI * a;
                        break;
                }
                hasilLabel.setText(String.format("Luas: %.2f, Keliling: %.2f", luas, keliling));
            } catch (NumberFormatException ex) {
                hasilLabel.setText("Input tidak valid");
            }
        });

        VBox vbox = new VBox(10, comboBangun, input1, input2, btnHitung, hasilLabel);
        vbox.setPadding(new Insets(20));

        Scene scene = new Scene(vbox, 350, 250);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
