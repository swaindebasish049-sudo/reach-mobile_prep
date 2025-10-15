package reachMobile.preparation.genericPrep;

public record BoundedGenericAverage<T extends Number>(T... numbers) {
    @SafeVarargs
    public BoundedGenericAverage {
    }

    public double average() {
        double sum = 0.0;
        for (T num : numbers) {
            sum += num.doubleValue();
        }
        return sum / numbers.length;
    }

    public static void main(String[] args) {
        BoundedGenericAverage<Integer> intAvg = new BoundedGenericAverage<>(10, 20, 30, 40);
        System.out.println("Average (Integers): " + intAvg.average());

        BoundedGenericAverage<Double> doubleAvg = new BoundedGenericAverage<>(1.5, 2.5, 3.5);
        System.out.println("Average (Doubles): " + doubleAvg.average());
    }
}
