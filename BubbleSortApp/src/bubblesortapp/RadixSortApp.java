/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bubblesortapp;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public class RadixSortApp extends Application {

    private int[] data;
    private final VBox chartContainer = new VBox(10);
    private final Text statusText = new Text("Siap untuk mengurutkan.");

    @Override
    public void start(Stage primaryStage) {
        data = new int[]{194, 691, 869, 224, 931, 591, 794, 18, 180, 287, 352, 441, 573, 429, 857};

        Button startButton = new Button("Mulai Radix Sort");
        startButton.setOnAction(e -> startSort());
        
        Button resetButton = new Button("Reset");
        resetButton.setOnAction(e -> reset());

        HBox controls = new HBox(10, startButton, resetButton);
        controls.setAlignment(Pos.CENTER);

        VBox root = new VBox(20, statusText, chartContainer, controls);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);

        updateChart();

        Scene scene = new Scene(root, 800, 500);
        primaryStage.setTitle("Visualisasi Radix Sort");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void updateChart() {
        chartContainer.getChildren().clear();
        HBox barContainer = new HBox(5);
        barContainer.setAlignment(Pos.BOTTOM_CENTER);

        int maxVal = Arrays.stream(data).max().getAsInt();
        double maxHeight = 300.0;
        
        for (int i = 0; i < data.length; i++) {
            Rectangle bar = new Rectangle(20, (double) data[i] / maxVal * maxHeight);
            bar.setFill(Color.CORNFLOWERBLUE);
            Text label = new Text(String.valueOf(data[i]));
            VBox barGroup = new VBox(5, bar, label);
            barGroup.setAlignment(Pos.BOTTOM_CENTER);
            barContainer.getChildren().add(barGroup);
        }
        chartContainer.getChildren().add(barContainer);
    }
    
    private void startSort() {
        statusText.setText("Mulai pengurutan...");
        new Thread(this::runRadixSort).start();
    }

    private void runRadixSort() {
        int max = Arrays.stream(data).max().getAsInt();
        for (int exp = 1; max / exp > 0; exp *= 10) {
            final int currentExp = exp;
            javafx.application.Platform.runLater(() -> statusText.setText("Mengurutkan berdasarkan digit " + currentExp));
            countSort(data, currentExp);
            javafx.application.Platform.runLater(this::updateChart);
            try {
                Thread.sleep(1000); // Jeda untuk visualisasi setiap digit
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        javafx.application.Platform.runLater(() -> statusText.setText("Pengurutan selesai!"));
    }

    private void countSort(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];
        Arrays.fill(count, 0);

        for (int i = 0; i < n; i++) count[(arr[i] / exp) % 10]++;
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }
        for (int i = 0; i < n; i++) arr[i] = output[i];
    }
    
    private void reset() {
        data = new int[]{194, 691, 869, 224, 931, 591, 794, 18, 180, 287, 352, 441, 573, 429, 857};
        updateChart();
        statusText.setText("Data telah direset.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
