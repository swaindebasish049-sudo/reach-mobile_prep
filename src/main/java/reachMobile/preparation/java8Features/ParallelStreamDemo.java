package reachMobile.preparation.java8Features;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ParallelStreamDemo {

    public static void main(String[] args) {
        System.out.println("=== Parallel Stream Performance Comparison ===\n");

        int[] sizes = {1_000_000, 5_000_000, 10_000_000};

        for (int size : sizes) {
            System.out.println("Testing with " + formatNumber(size) + " integers:");
            System.out.println("-------------------------------------------");

            List<Integer> numbers = IntStream.rangeClosed(1, size)
                    .boxed()
                    .collect(Collectors.toList());

            long sequentialStart = System.currentTimeMillis();
            long sequentialSum = numbers.stream()
                    .mapToLong(Integer::longValue)
                    .sum();
            long sequentialEnd = System.currentTimeMillis();
            long sequentialTime = sequentialEnd - sequentialStart;

            long parallelStart = System.currentTimeMillis();
            long parallelSum = numbers.parallelStream()
                    .mapToLong(Integer::longValue)
                    .sum();
            long parallelEnd = System.currentTimeMillis();
            long parallelTime = parallelEnd - parallelStart;

            System.out.println("Sequential Stream:");
            System.out.println("  Time: " + sequentialTime + " ms");
            System.out.println("  Sum: " + formatNumber(sequentialSum));

            System.out.println("\nParallel Stream:");
            System.out.println("  Time: " + parallelTime + " ms");
            System.out.println("  Sum: " + formatNumber(parallelSum));

            double speedup = (double) sequentialTime / parallelTime;
            System.out.println("\nSpeedup: " + String.format("%.2fx", speedup));
            System.out.println("Performance gain: " +
                    String.format("%.1f%%", (speedup - 1) * 100));

            System.out.println("\n===========================================\n");
        }

        demonstrateParallelOperations();

        showSystemInfo();
    }

    private static void demonstrateParallelOperations() {
        System.out.println("=== Additional Parallel Stream Operations ===\n");

        int size = 1_000_000;
        List<Integer> numbers = IntStream.rangeClosed(1, size)
                .boxed()
                .collect(Collectors.toList());

        System.out.println("Operation: Filter even numbers and sum");

        long start = System.currentTimeMillis();
        long sequentialEvenSum = numbers.stream()
                .filter(n -> n % 2 == 0)
                .mapToLong(Integer::longValue)
                .sum();
        long sequentialFilterTime = System.currentTimeMillis() - start;

        start = System.currentTimeMillis();
        long parallelEvenSum = numbers.parallelStream()
                .filter(n -> n % 2 == 0)
                .mapToLong(Integer::longValue)
                .sum();
        long parallelFilterTime = System.currentTimeMillis() - start;

        System.out.println("Sequential: " + sequentialFilterTime + " ms");
        System.out.println("Parallel: " + parallelFilterTime + " ms");
        System.out.println("Speedup: " + String.format("%.2fx",
                (double) sequentialFilterTime / parallelFilterTime));

        System.out.println("\nOperation: Square each number and sum");

        start = System.currentTimeMillis();
        long sequentialSquareSum = numbers.stream()
                .mapToLong(n -> (long) n * n)
                .sum();
        long sequentialSquareTime = System.currentTimeMillis() - start;

        start = System.currentTimeMillis();
        long parallelSquareSum = numbers.parallelStream()
                .mapToLong(n -> (long) n * n)
                .sum();
        long parallelSquareTime = System.currentTimeMillis() - start;

        System.out.println("Sequential: " + sequentialSquareTime + " ms");
        System.out.println("Parallel: " + parallelSquareTime + " ms");
        System.out.println("Speedup: " + String.format("%.2fx",
                (double) sequentialSquareTime / parallelSquareTime));

        System.out.println("\n===========================================\n");
    }

    private static void showSystemInfo() {
        System.out.println("=== System Information ===");
        System.out.println("Available processors: " +
                Runtime.getRuntime().availableProcessors());
        System.out.println("Max memory: " +
                formatBytes(Runtime.getRuntime().maxMemory()));
        System.out.println("Total memory: " +
                formatBytes(Runtime.getRuntime().totalMemory()));
        System.out.println("Free memory: " +
                formatBytes(Runtime.getRuntime().freeMemory()));
        System.out.println("\nNote: Parallel streams use ForkJoinPool.commonPool()");
        System.out.println("Default parallelism: " +
                (Runtime.getRuntime().availableProcessors() - 1));
    }

    private static String formatNumber(long number) {
        return String.format("%,d", number);
    }

    private static String formatBytes(long bytes) {
        long mb = bytes / (1024 * 1024);
        return String.format("%,d MB", mb);
    }
}
