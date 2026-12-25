package com.mycompany.bucketsortvisualizer;

import java.util.*;

public class InputHandler {

    public static int[] customInput(Scanner sc) {
        System.out.print("Enter array size: ");
        int size = sc.nextInt();

        int[] array = new int[size];

        System.out.println("Enter numbers:");

        for (int i = 0; i < size; i++) {
            array[i] = sc.nextInt();
        }

        return array;
    }

    public static int[] randomInput(int size) {
        Random random = new Random();
        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(100);
        }

        return array;
    }

    public static void displayArray(int[] array) {
        System.out.println("Input Array: " + Arrays.toString(array));
    }

    public static ArrayList<ArrayList<Integer>> initializeBuckets(int bucketCount) {
        ArrayList<ArrayList<Integer>> buckets = new ArrayList<>();

        for (int i = 0; i < bucketCount; i++) {
            buckets.add(new ArrayList<Integer>());
        }

        return buckets;
    }

    public static void displayBuckets(ArrayList<ArrayList<Integer>> buckets) {
        for (int i = 0; i < buckets.size(); i++) {
            System.out.println("Bucket " + i + ": " + buckets.get(i));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Bucket Sort Visualizer ===");
        System.out.println("1. Custom Input");
        System.out.println("2. Random Input");
        System.out.print("Choose option: ");

        int choice = sc.nextInt();

        int[] array;

        if (choice == 1) {
            array = customInput(sc);
        } else {
            System.out.print("Enter array size: ");
            int size = sc.nextInt();

            array = randomInput(size);
        }

        displayArray(array);

        ArrayList<ArrayList<Integer>> buckets = initializeBuckets(10);

        System.out.println("\nBuckets Initialized:");
        displayBuckets(buckets);

        System.out.println("\nInput and buckets are ready for Scatter Phase.");

        
    }
}
