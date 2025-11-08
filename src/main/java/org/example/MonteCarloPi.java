package org.example;


public class MonteCarloPi {
    private int insideCircle = 0;
    private int total = 0;
    private int threads;

    public MonteCarloPi(int threadsNum) {
        this.threads = threadsNum;
    }


    public double getPi() {
        return (double) insideCircle / total * 4;
    }

    public void setThreads(int threads) {
        this.threads = threads;
    }

    public int getTotal() {
        return total;
    }
    public int getThreads() {
        return threads;
    }


    public void generateThreads() throws InterruptedException {
        CalculatePiThread[] threadsList = new CalculatePiThread[this.threads];
        for (int i = 0; i < this.threads; i++) {
            CalculatePiThread thread = new CalculatePiThread( 1000000000 /  this.threads, i);
            threadsList[i] = thread;
            thread.start();
        }
        for (CalculatePiThread th : threadsList) {
            th.join();
        }

        for  (CalculatePiThread th : threadsList) {
            this.total += th.getTotal();
            this.insideCircle += th.getInside();
        }
        System.out.println(getPi());
    }


}
