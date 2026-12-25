
package com.mycompany.bucketsortvisualizer;

import java.util.ArrayList;
import java.util.List;

public class Step {

    private String phase;
    private String description;
    private double[] array;
    private List<List<Double>> buckets;
    private int activeArrayIndex;
    private int activeBucketIndex;

    // Constructor
    public Step(
            String phase,
            String description,
            double[] array,
            List<List<Double>> buckets,
            int activeArrayIndex,
            int activeBucketIndex) {

        this.phase = phase;
        this.description = description;

        this.array = array.clone();

        this.buckets = new ArrayList<>();

        for (List<Double> bucket : buckets) {
            this.buckets.add(new ArrayList<>(bucket));
        }

        this.activeArrayIndex = activeArrayIndex;
        this.activeBucketIndex = activeBucketIndex;
    }

    public String getPhase() {
        return phase;
    }

    public String getDescription() {
        return description;
    }

    public double[] getArray() {
        return array.clone();
    }

    public List<List<Double>> getBuckets() {
        List<List<Double>> copy = new ArrayList<>();

        for (List<Double> bucket : buckets) {
            copy.add(new ArrayList<>(bucket));
        }

        return copy;
    }

    public int getActiveArrayIndex() {
        return activeArrayIndex;
    }

    public int getActiveBucketIndex() {
        return activeBucketIndex;
    }
}
