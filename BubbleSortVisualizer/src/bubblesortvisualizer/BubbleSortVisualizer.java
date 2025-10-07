/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bubblesortvisualizer;


import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.text.Font;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.Random;
/**
 *
 * @author LENOVO
 */
public class BubbleSortVisualizer extends Application {
    
    private int[] data;
    private HBox barContainer;
    private Label statusLabel;
    
    private long startTime;
    private long comparisonCount = 0;

    @Override
    public void start(Stage primaryStage) {
        data = generateRandomArray(15, 1, 100);

        barContainer = new HBox(5);
        barContainer.setStyle("-fx-background-color: #f0f0f0; -fx-alignment: bottom-center;");
        updateBars(null, null);

        statusLabel = new Label("Status: Menunggu...");
        statusLabel.setFont(new Font("Arial", 14));
        statusLabel.setStyle("-fx-padding: 10; -fx-font-weight: bold;");

        BorderPane root = new BorderPane();
        root.setTop(statusLabel);
        root.setCenter(barContainer);

        Scene scene = new Scene(root, 600, 450);
        primaryStage.setTitle("Bubble Sort Visualizer");
        primaryStage.setScene(scene);
        primaryStage.show();

        startSorting();
    }

    private void updateBars(Integer index1, Integer index2) {
        barContainer.getChildren().clear();
        for (int i = 0; i < data.length; i++) {
            Rectangle rect = new Rectangle(20, data[i] * 3.5);
            
            if (index1 != null && (i == index1 || i == index2)) {
                rect.setFill(Color.ORANGE);
            } else {
                rect.setFill(Color.CORNFLOWERBLUE);
            }
            
            barContainer.getChildren().add(rect);
        }
    }

    private void startSorting() {
        ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();
        Runnable sortTask = () -> {
            int n = data.length;
            startTime = System.currentTimeMillis();
            comparisonCount = 0;

            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    final int finalJ = j;
                    
                    Platform.runLater(() -> updateBars(finalJ, finalJ + 1));
                    
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    
                    comparisonCount++; // Menambah hitungan perbandingan

                    if (data[finalJ] > data[finalJ + 1]) {
                        int temp = data[finalJ];
                        data[finalJ] = data[finalJ + 1];
                        data[finalJ + 1] = temp;

                        Platform.runLater(() -> updateBars(finalJ + 1, finalJ));
                    }
                }
            }
            
            Platform.runLater(() -> {
                for(int i = 0; i < barContainer.getChildren().size(); i++) {
                    Rectangle r = (Rectangle) barContainer.getChildren().get(i);
                    r.setFill(Color.LIMEGREEN);
                }
                long endTime = System.currentTimeMillis();
                long duration = endTime - startTime;
                statusLabel.setText("Status: Selesai diurutkan! | Waktu: " + duration + " ms | Perbandingan: " + comparisonCount);
            });
            executor.shutdown();
        };

        executor.schedule(sortTask, 1, TimeUnit.SECONDS);
    }
    
    private int[] generateRandomArray(int size, int min, int max) {
        int[] array = new int[size];
        Random random = new Random();
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(max - min + 1) + min;
        }
        return array;
    }

    public static void main(String[] args) {
        launch(args);
    }
    
}
