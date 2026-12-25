
package com.mycompany.bucketsortvisualizer;

import java.util.List;

public class BucketGather {

    /**
     * Combines all sorted buckets into the original array.
     */
    public static void gatherElements(
            double[] currentArray,
            List<List<Double>> buckets,
            List<Step> steps) {

        // Announce the beginning of Gather Phase
        steps.add(new Step(
                "GATHER",
                "Starting Gather Phase: combining all sorted buckets.",
                currentArray,
                buckets,
                -1,
                -1
        ));

        int arrayIndex = 0;

        // Visit each bucket from first to last
        for (int b = 0; b < buckets.size(); b++) {

            List<Double> bucket = buckets.get(b);

            // Process every element inside the current bucket
            for (int i = 0; i < bucket.size(); i++) {

                double value = bucket.get(i);

                // Copy element into the main array
                currentArray[arrayIndex] = value;

                // Record the gathering step
                steps.add(new Step(
                        "GATHER",
                        String.format(
                                "Collected %.2f from Bucket %d and placed it at array index %d.",
                                value, b, arrayIndex
                        ),
                        currentArray,
                        buckets,
                        arrayIndex,
                        b
                ));

                arrayIndex++;
            }
        }

        // Confirm gathering is completed
        steps.add(new Step(
                "GATHER_COMPLETE",
                "Gather Phase complete! Final sorted array: "
                        + java.util.Arrays.toString(currentArray),
                currentArray,
                buckets,
                -1,
                -1
        ));
    }
}
