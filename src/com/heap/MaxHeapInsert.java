package com.heap;

public class MaxHeapInsert {


    public static void insert(int[] heap, int size, int value) {

        // Step 1: Insert at the last position
        heap[size] = value;
        int current = size;

        // Step 2: Heapify Up
        while (current > 0) {

            int parent = (current - 1) / 2;

            if (heap[current] > heap[parent]) {

                // Swap
                int temp = heap[current];
                heap[current] = heap[parent];
                heap[parent] = temp;

                current = parent;
            } else {
                break;
            }
        }
        // Print the heap
        System.out.println("Heap after insertion:");
        for (int i = 0; i <= size; i++) {
            System.out.print(heap[i] + " ");
        }
    }

    public static void main(String[] args) {

        // Extra space for insertion
        int[] heap = new int[10];

        // Initial Max Heap
        heap[0] = 50;
        heap[1] = 30;
        heap[2] = 40;
        heap[3] = 10;
        heap[4] = 5;
        heap[5] = 20;
        heap[6] = 30;

        int size = 7; // Current number of elements

        // Insert 60
        insert(heap, size, 60);
    }
}