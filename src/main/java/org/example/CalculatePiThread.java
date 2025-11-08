package org.example;

import java.util.concurrent.ThreadLocalRandom;

public class CalculatePiThread extends Thread {
    private final int iterations;
    private final int threadId;
    private long executionTime;

    private int inside;
    private int total;

    public CalculatePiThread(int iterations, int threadId) {
        this.iterations = iterations;
        this.threadId = threadId;
    }

    public boolean putDot() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        double x = random.nextDouble();
        double y = random.nextDouble();
        return isInCircle(x, y);
    }

    private boolean isInCircle(double x, double y) {
        return x *  x + y * y <= 1;
    }

    @Override
    public void run() {
        long start = System.currentTimeMillis();
        boolean isInside;
        for (int i = 0; i < iterations; i++) {
            isInside = putDot();
            if (isInside) {
                inside++;
            }
            total++;
        }

        long end = System.currentTimeMillis();
        executionTime = end - start;

        System.out.println("Thread " + threadId + " finished in " + executionTime + "ms");
    }

    public int getTotal() {
        return total;
    }

    public int getInside() {
        return inside;
    }

    public long getExecutionTime() {
        return executionTime;
    }


}
