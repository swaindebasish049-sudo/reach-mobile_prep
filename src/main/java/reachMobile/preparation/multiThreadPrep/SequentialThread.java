package reachMobile.preparation.multiThreadPrep;

public class SequentialThread {
    private int number = 1;
    private final Object lock = new Object();

    public void printEven() {
        synchronized (lock) {
            for (int i = 2; i <= 10; i += 2) {
                System.out.println("Even: " + i);
                lock.notifyAll();
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void printOdd() {
        synchronized (lock) {
            for (int i = 1; i < 10; i += 2) {
                System.out.println("Odd: " + i);
                lock.notifyAll();
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void printSum() {
        synchronized (lock) {
            for (int i = 1; i <= 5; i++) {
                int even = i * 2;
                int odd = even - 1;
                int sum = even + odd;
                System.out.println("Sum(" + even + " + " + odd + ") = " + sum);
                lock.notifyAll();
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        SequentialThread seq = new SequentialThread();

        Thread t1 = new Thread(seq::printEven);
        Thread t2 = new Thread(seq::printOdd);
        Thread t3 = new Thread(seq::printSum);

        t1.start();
        t2.start();
        t3.start();
    }
}

