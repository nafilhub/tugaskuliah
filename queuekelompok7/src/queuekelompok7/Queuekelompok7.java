/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package queuekelompok7;

/**
 *
 * @author LENOVO
 */
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Queuekelompok7 {
    public static void main(String[] args) {
        int kapasitas = 3; // batas maksimal antrian
        int kapasitasarr = 4;
        // =============================
        // 1. Queue dengan LinkedList
        // =============================
        System.out.println("=== Queue dengan LinkedList ===");
        Queue<Integer> queue = new LinkedList<>();
        System.out.println("Apakah queue kosong? " + queue.isEmpty());
        // Enqueue (tambah data)
        if (queue.size() < kapasitas) {
            queue.add(10);
            System.out.println("10 dimasukkan ke queue");
        }
        if (queue.size() < kapasitas) {
            queue.add(20);
            System.out.println("20 dimasukkan ke queue");
        }
        if (queue.size() < kapasitas) {
            queue.add(30);
            System.out.println("30 dimasukkan ke queue");
        }
        // coba masukkan lagi
        if (queue.size() < kapasitas) {
            queue.add(40);
            System.out.println("40 dimasukkan ke queue");
        } else {
            System.out.println("Queue penuh! Tidak bisa menambahkan 40");
        }

        // Tampilkan isi
        System.out.println("Isi queue: " + queue);

        // Dequeue (ambil data)
        if (queue.isEmpty()) {
            System.out.println("Queue kosong! Tidak bisa dequeue");
        } else {
            int removed = queue.poll();
            System.out.println("Elemen dihapus: " + removed);
        }

        // Tampilkan isi lagi
        System.out.println("Isi queue setelah dequeue: " + queue);

        // Peek (lihat depan)
        if (!queue.isEmpty()) {
            System.out.println("Elemen paling depan: " + queue.peek());
        } else {
            System.out.println("Queue kosong!");
        }

        if (queue.size() < kapasitas) {
            queue.add(40);
            System.out.println("40 dimasukkan ke queue");
        } else {
            System.out.println("Queue penuh! Tidak bisa menambahkan 40");
        }

        System.out.println("Isi queue setelah enqueue: " + queue);

        System.out.println("Apakah queue penuh? " + (queue.size() == kapasitas));

        // =============================
        // 2. Queue dengan Array Statis
        // =============================
        System.out.println("\n=== Queue dengan Array Statis ===");
        int[] arrQueue = new int[kapasitasarr];
        int front = 0, rear = -1, count = 0;

        // Enqueue
        if (count < kapasitas) {
            arrQueue[++rear] = 10; count++;
            System.out.println("10 dimasukkan ke queue");
        }
        if (count < kapasitas) {
            arrQueue[++rear] = 20; count++;
            System.out.println("20 dimasukkan ke queue");
        }
        if (count < kapasitas) {
            arrQueue[++rear] = 30; count++;
            System.out.println("30 dimasukkan ke queue");
        }
        if (count < kapasitas) {
            arrQueue[++rear] = 40; count++;
            System.out.println("40 dimasukkan ke queue");
        } else {
            System.out.println("Queue penuh! Tidak bisa menambahkan 40");
        }

        // Tampilkan isi
        tampilkanArrayQueue(arrQueue, front, rear);

        // Dequeue
        if (count > 0) {
            int removed = arrQueue[front];
            front++; count--;
            System.out.println("Elemen dihapus: " + removed);
        } else {
            System.out.println("Queue kosong! Tidak bisa dequeue");
        }

        // Tampilkan isi lagi
        tampilkanArrayQueue(arrQueue, front, rear);

        // Peek
        if (count > 0) {
            System.out.println("Elemen paling depan: " + arrQueue[front]);
        } else {
            System.out.println("Queue kosong!");
        }

        if (count < kapasitas) {
            arrQueue[++rear] = 40; count++;
            System.out.println("40 dimasukkan ke queue");
        } else {
            System.out.println("Queue penuh! Tidak bisa menambahkan 40");
        }

        tampilkanArrayQueue(arrQueue, front, rear);
        System.out.println("Apakah queue penuh? " + (count == kapasitasarr));

       
        // 3. Circular Queue
        
        System.out.println("\n=== Circular Queue ===");
        int[] circQueue = new int[kapasitas];
        int f = 0, r = -1, c = 0;

        // Enqueue
        if (c < kapasitas) { r = (r + 1) % kapasitas; circQueue[r] = 10; c++; System.out.println("10 dimasukkan ke queue"); }
        if (c < kapasitas) { r = (r + 1) % kapasitas; circQueue[r] = 20; c++; System.out.println("20 dimasukkan ke queue"); }
        if (c < kapasitas) { r = (r + 1) % kapasitas; circQueue[r] = 30; c++; System.out.println("30 dimasukkan ke queue"); }
        if (c < kapasitas) { r = (r + 1) % kapasitas; circQueue[r] = 40; c++; System.out.println("40 dimasukkan ke queue"); }
        else { System.out.println("Queue penuh! Tidak bisa menambahkan 40"); }

        tampilkanCircularQueue(circQueue, f, r, c, kapasitas);

        // Dequeue
        if (c > 0) {
            int removed = circQueue[f];
            f = (f + 1) % kapasitas; c--;
            System.out.println("Elemen dihapus: " + removed);
        } else {
            System.out.println("Queue kosong! Tidak bisa dequeue");
        }

        tampilkanCircularQueue(circQueue, f, r, c, kapasitas);

        // Peek
        if (c > 0) {
            System.out.println("Elemen paling depan: " + circQueue[f]);
        } else {
            System.out.println("Queue kosong!");
        }

        if (c < kapasitas) {
            r = (r + 1) % kapasitas; circQueue[r] = 40; c++;
            System.out.println("40 dimasukkan ke queue");
        } else {
            System.out.println("Queue penuh! Tidak bisa menambahkan 40");
        }

        tampilkanCircularQueue(circQueue, f, r, c, kapasitas);
        System.out.println("Apakah queue penuh? " + (c == kapasitas));
        
        // =============================
// 4. Priority Queue
// =============================
System.out.println("\n=== Priority Queue ===");
PriorityQueue<Integer> pQueue = new PriorityQueue<>();

// Enqueue (otomatis diurutkan dari kecil → besar)
pQueue.add(30);
System.out.println("30 dimasukkan ke priority queue");
pQueue.add(10);
System.out.println("10 dimasukkan ke priority queue");
pQueue.add(20);
System.out.println("20 dimasukkan ke priority queue");

// Tampilkan isi (tidak selalu urut kalau langsung print objek, 
// tapi saat polling/peek pasti urut)
System.out.println("Isi priority queue: " + pQueue);

// Dequeue (ambil elemen prioritas tertinggi = paling kecil)
if (!pQueue.isEmpty()) {
    int removed = pQueue.poll();
    System.out.println("Elemen dengan prioritas tertinggi dihapus: " + removed);
}

// Peek (lihat elemen dengan prioritas tertinggi)
if (!pQueue.isEmpty()) {
    System.out.println("Elemen dengan prioritas tertinggi: " + pQueue.peek());
}

        
    }
    
    

    private static void tampilkanArrayQueue(int[] arr, int front, int rear) {
        System.out.print("Isi queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    private static void tampilkanCircularQueue(int[] arr, int f, int r, int count, int kapasitas) {
        System.out.print("Isi queue: ");
        for (int i = 0; i < count; i++) {
            int index = (f + i) % kapasitas;
            System.out.print(arr[index] + " ");
        }
        System.out.println();
        
    }
    
    
 
}

