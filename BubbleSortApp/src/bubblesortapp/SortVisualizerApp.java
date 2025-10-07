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
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.Arrays;
import java.util.Random;

public class SortVisualizerApp extends Application {

    private int[] data;
    private VBox visualizationPane;
    private HBox controlsPane;
    private ComboBox<String> algorithmSelector;
    private ComboBox<String> dataSelector;
    private Text statusText = new Text("Siap untuk mengurutkan.");

    // Data yang diminta
    private final int[] DATA_ANGKA_TUGAS1 = {66, 4, 84, 91, 100, 72, 70, 37, 61, 16, 64, 3, 25, 5, 9, 94, 59, 27, 78, 89};
    private final int[] DATA_ANGKA_TUGAS2 = {194, 691, 869, 224, 931, 591, 794, 18, 180, 287, 352, 441, 573, 429, 857};
    private final char[] DATA_HURUF = {'V', 'U', 'Z', 'G', 'D', 'H', 'B', 'P', 'F', 'K', 'S', 'J', 'W', 'N', 'T', 'M', 'I', 'R', 'Q', 'X', 'C', 'L', 'A', 'O', 'E', 'Y'};

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        algorithmSelector = new ComboBox<>();
        algorithmSelector.getItems().addAll("Bubble Sort", "Radix Sort"); // Hanya contoh
        algorithmSelector.setPromptText("Pilih Algoritma");
        
        dataSelector = new ComboBox<>();
        dataSelector.getItems().addAll("Data Angka Tugas 1", "Data Angka Tugas 2"); // Hanya contoh
        dataSelector.setPromptText("Pilih Data");

        Button loadButton = new Button("Muat Data");
        loadButton.setOnAction(e -> loadData());

        HBox topControls = new HBox(10, new Label("Algoritma:"), algorithmSelector, new Label("Data:"), dataSelector, loadButton);
        topControls.setPadding(new Insets(10));
        topControls.setAlignment(Pos.CENTER);
        root.setTop(topControls);

        visualizationPane = new VBox();
        visualizationPane.setAlignment(Pos.CENTER);
        root.setCenter(new StackPane(visualizationPane));

        controlsPane = new HBox(10, statusText);
        controlsPane.setPadding(new Insets(10));
        controlsPane.setAlignment(Pos.CENTER);
        root.setBottom(controlsPane);

        Scene scene = new Scene(root, 1000, 700);
        primaryStage.setTitle("Visualisasi Algoritma Pengurutan Sederhana");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void loadData() {
        String selectedAlgo = algorithmSelector.getValue();
        String selectedData = dataSelector.getValue();
        if (selectedData == null) return;

        if ("Data Angka Tugas 1".equals(selectedData)) {
            data = Arrays.copyOf(DATA_ANGKA_TUGAS1, DATA_ANGKA_TUGAS1.length);
        } else if ("Data Angka Tugas 2".equals(selectedData)) {
            data = Arrays.copyOf(DATA_ANGKA_TUGAS2, DATA_ANGKA_TUGAS2.length);
        } else {
            data = new int[0];
        }

        updateChart(data, -1, -1);
        updateControls(selectedAlgo);
    }
    
    private void updateControls(String algoName) {
        controlsPane.getChildren().clear();
        Button startButton = new Button("Mulai " + algoName);
        startButton.setOnAction(e -> {
            new Thread(() -> {
                if ("Bubble Sort".equals(algoName)) {
                    runBubbleSort();
                } else if ("Radix Sort".equals(algoName)) {
                    runRadixSort();
                }
            }).start();
        });
        controlsPane.getChildren().addAll(startButton, statusText);
    }

    private void updateChart(int[] currentData, int highlightIdx1, int highlightIdx2) {
        if (currentData == null || currentData.length == 0) return;
        
        visualizationPane.getChildren().clear();
        HBox barContainer = new HBox(5);
        barContainer.setAlignment(Pos.BOTTOM_CENTER);

        int maxVal = Arrays.stream(currentData).max().orElse(1);
        double maxHeight = 400.0;
        
        for (int i = 0; i < currentData.length; i++) {
            Rectangle bar = new Rectangle(20, (double) currentData[i] / maxVal * maxHeight);
            bar.setFill(Color.CORNFLOWERBLUE);
            if (i == highlightIdx1 || i == highlightIdx2) {
                bar.setFill(Color.ORANGE);
            }
            Text label = new Text(String.valueOf(currentData[i]));
            VBox barGroup = new VBox(5, bar, label);
            barGroup.setAlignment(Pos.BOTTOM_CENTER);
            barContainer.getChildren().add(barGroup);
        }
        visualizationPane.getChildren().add(barContainer);
    }
    
    // --- Logika Bubble Sort ---
    private void runBubbleSort() {
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                final int finalJ = j;
                final int finalI = i;
                
                javafx.application.Platform.runLater(() -> {
                    statusText.setText("Iterasi " + (finalI + 1) + ", Membandingkan indeks " + finalJ + " dan " + (finalJ + 1));
                    updateChart(data, finalJ, finalJ + 1);
                });
                
                sleep(50);
                
                if (data[j] > data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                    
                    javafx.application.Platform.runLater(() -> {
                        statusText.setText("Menukar " + data[finalJ + 1] + " dan " + data[finalJ]);
                        updateChart(data, finalJ, finalJ + 1);
                    });
                    sleep(50);
                }
            }
        }
        javafx.application.Platform.runLater(() -> statusText.setText("Bubble Sort Selesai!"));
    }

    // --- Logika Radix Sort ---
    private void runRadixSort() {
        int max = Arrays.stream(data).max().getAsInt();
        for (int exp = 1; max / exp > 0; exp *= 10) {
            final int finalExp = exp;
            javafx.application.Platform.runLater(() -> statusText.setText("Mengurutkan berdasarkan digit " + finalExp));
            
            countSort(data, finalExp);
            
            javafx.application.Platform.runLater(() -> updateChart(data, -1, -1));
            sleep(500);
        }
        javafx.application.Platform.runLater(() -> statusText.setText("Radix Sort Selesai!"));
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
    
    private void sleep(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}