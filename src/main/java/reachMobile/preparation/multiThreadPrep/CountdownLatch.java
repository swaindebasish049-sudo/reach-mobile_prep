package reachMobile.preparation.multiThreadPrep;

import java.util.concurrent.CountDownLatch;

public class CountdownLatch {
    public static void main(String[] args) throws InterruptedException {
        int threadCount = 3;
        CountDownLatch latch = new CountDownLatch(threadCount);

        for (int i = 1; i <= threadCount; i++) {
            final int threadId = i;
            new Thread(() -> {
                System.out.println("Thread " + threadId + " is working...");
                try {
                    Thread.sleep(1000 * threadId);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Thread " + threadId + " finished.");
                latch.countDown();
            }).start();
        }

        latch.await(); // Main thread waits
        System.out.println("All threads have finished. Main thread proceeds.");
    }
}

