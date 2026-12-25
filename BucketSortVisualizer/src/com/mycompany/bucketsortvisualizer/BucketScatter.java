package com.mycompany.bucketsortvisualizer;

import java.util.List;

public class BucketScatter {

    /**
     * Distributes every element from the input array into its corresponding bucket
     * and records step-by-step snapshots for the Scatter Phase visualization.
     *
     * @param currentArray The input array (initialized by InputHandler)
     * @param buckets      The empty 2D list of buckets (initialized by InputHandler)
     * @param steps        The shared list of Step snapshots for visualization
     */
    public static void scatterElements(double[] currentArray, List<List<Double>> buckets, List<Step> steps) {
        int bucketCount = buckets.size();

        if (currentArray.length == 0 || bucketCount == 0) {
            steps.add(new Step(
                "SCATTER_COMPLETE",
                "No elements or buckets available for the Scatter Phase.",
                currentArray,
                buckets,
                -1,
                -1
            ));
            return;
        }

        // Find min and max so the formula works for both [0, 1) decimals and [0, 99] integers
        double min = currentArray[0];
        double max = currentArray[0];
        for (double value : currentArray) {
            if (value < min) min = value;
            if (value > max) max = value;
        }
        double range = max - min;

        // Announce start of Scatter Phase
        steps.add(new Step(
            "SCATTER",
            String.format("Starting Scatter Phase: distributing %d elements into %d buckets.", currentArray.length, bucketCount),
            currentArray,
            buckets,
            -1,
            -1
        ));

        // Distribute each element one by one
        for (int i = 0; i < currentArray.length; i++) {
            double value = currentArray[i];

            // Snapshot 1: Highlight the current element in the main array
            steps.add(new Step(
                "SCATTER",
                String.format("Selected element %.2f at index %d.", value, i),
                currentArray,
                buckets,
                i,
                -1
            ));

            // Calculate target bucket index (guarded against division by zero if all values are equal)
            int bucketIndex;
            if (range == 0) {
                bucketIndex = 0;
            } else {
                bucketIndex = (int) (((value - min) / range) * (bucketCount - 1));
            }

            // Place element into the target bucket
            buckets.get(bucketIndex).add(value);

            // Snapshot 2: Record placement into the target bucket
            steps.add(new Step(
                "SCATTER",
                String.format("Placed %.2f (from index %d) into Bucket %d.", value, i, bucketIndex),
                currentArray,
                buckets,
                i,
                bucketIndex
            ));
        }

        // Final handoff snapshot before Muzam's Individual Bucket Sorting starts
        steps.add(new Step(
            "SCATTER_COMPLETE",
            "Scatter Phase complete. All elements distributed and ready for Individual Bucket Sorting.",
            currentArray,
            buckets,
            -1,
            -1
        ));
    }
}