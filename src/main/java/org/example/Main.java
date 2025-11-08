package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();
        MonteCarloPi pi = new MonteCarloPi(128);
        pi.generateThreads();
        System.out.println("Iterations " + pi.getTotal());
        System.out.println("Threads: " + pi.getThreads());
        long end = System.currentTimeMillis();
        System.out.println("Total time: " + (end - start) + "ms");
    }
}