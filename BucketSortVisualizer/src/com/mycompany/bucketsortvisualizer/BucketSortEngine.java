
package com.mycompany.bucketsortvisualizer;

import java.util.ArrayList;
import java.util.List;

public class BucketSortEngine {

    private static final int BUCKET_COUNT = 10;

    public static List<Step> execute(double[] inputArray) {

        // Store all animation snapshots
        List<Step> steps = new ArrayList<>();

        // Create a working copy of the input array
        double[] currentArray = inputArray.clone();

        // Initialize empty buckets
        List<List<Double>> buckets = new ArrayList<>();

        for (int i = 0; i < BUCKET_COUNT; i++) {
            buckets.add(new ArrayList<Double>());
        }

        // Record initial state
        steps.add(new Step(
                "START",
                "Bucket Sort started. Original input array is ready.",
                currentArray,
                buckets,
                -1,
                -1
        ));

        // Phase 1: Scatter
        BucketScatter.scatterElements(
                currentArray,
                buckets,
                steps
        );

        // Phase 2: Individual Bucket Sorting
        BucketSorter.sortAllBuckets(
                currentArray,
                buckets,
                steps
        );

        // Phase 3: Gather
        BucketGather.gatherElements(
                currentArray,
                buckets,
                steps
        );

        return steps;
    }
}
