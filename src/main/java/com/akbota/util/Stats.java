package com.akbota.util;

public class Stats {
    public long comparisons = 0;
    public long unions = 0;
    public long finds = 0;
    public long pqOps = 0;

    private long startNs;
    private long endNs;

    public void startTimer() {
        startNs = System.nanoTime();
    }

    public void stopTimer() {
        endNs = System.nanoTime();
    }

    public double elapsedMs() {
        return (endNs - startNs) / 1_000_000.0;
    }

    public long totalOps() {
        return comparisons + unions + finds + pqOps;
    }
}
