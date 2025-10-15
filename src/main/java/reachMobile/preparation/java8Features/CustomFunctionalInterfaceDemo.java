package reachMobile.preparation.java8Features;

import java.util.Arrays;
import java.util.List;

@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

@FunctionalInterface
interface StringProcessor {
    String process(String input);

    default String processAndUpperCase(String input) {
        return process(input).toUpperCase();
    }
}

@FunctionalInterface
interface Validator<T> {
    boolean validate(T value);

    static <T> Validator<T> alwaysTrue() {
        return value -> true;
    }
}

@FunctionalInterface
interface TriFunction<T, U, V, R> {
    R apply(T t, U u, V v);
}

public class CustomFunctionalInterfaceDemo {

    public static void main(String[] args) {
        System.out.println("=== Custom Functional Interface Demo ===\n");

        System.out.println("--- MathOperation ---");
        MathOperation add = (a, b) -> a + b;
        MathOperation subtract = (a, b) -> a - b;
        MathOperation multiply = (a, b) -> a * b;
        MathOperation divide = (a, b) -> b != 0 ? a / b : 0;

        System.out.println("10 + 5 = " + calculate(10, 5, add));
        System.out.println("10 - 5 = " + calculate(10, 5, subtract));
        System.out.println("10 * 5 = " + calculate(10, 5, multiply));
        System.out.println("10 / 5 = " + calculate(10, 5, divide));

        System.out.println("\n--- StringProcessor ---");
        StringProcessor removeSpaces = str -> str.replaceAll("\\s+", "");
        StringProcessor reverse = str -> new StringBuilder(str).reverse().toString();
        StringProcessor addPrefix = str -> "PREFIX_" + str;

        String test = "Hello World";
        System.out.println("Original: " + test);
        System.out.println("Remove spaces: " + removeSpaces.process(test));
        System.out.println("Reverse: " + reverse.process(test));
        System.out.println("Add prefix: " + addPrefix.process(test));
        System.out.println("Add prefix + uppercase: " + addPrefix.processAndUpperCase(test));

        System.out.println("\n--- Validator ---");
        Validator<Integer> isPositive = num -> num > 0;
        Validator<Integer> isEven = num -> num % 2 == 0;
        Validator<String> isNotEmpty = str -> str != null && !str.isEmpty();

        List<Integer> numbers = Arrays.asList(-5, 0, 3, 8, 15, 20);
        System.out.println("Positive numbers: " + filterByValidator(numbers, isPositive));
        System.out.println("Even numbers: " + filterByValidator(numbers, isEven));

        List<String> strings = Arrays.asList("Hello", "", "World", null, "Java");
        System.out.println("Non-empty strings: " + filterByValidator(strings, isNotEmpty));

        System.out.println("\n--- TriFunction ---");
        TriFunction<Integer, Integer, Integer, Integer> sumThree = (a, b, c) -> a + b + c;
        TriFunction<String, String, String, String> concatenateThree =
                (s1, s2, s3) -> s1 + " " + s2 + " " + s3;

        System.out.println("Sum of 10, 20, 30: " + sumThree.apply(10, 20, 30));
        System.out.println("Concatenate: " + concatenateThree.apply("Java", "is", "awesome"));

        System.out.println("\n--- Method References ---");
        MathOperation maxOperation = Math::max;
        MathOperation minOperation = Math::min;

        System.out.println("Max of 15 and 25: " + calculate(15, 25, maxOperation));
        System.out.println("Min of 15 and 25: " + calculate(15, 25, minOperation));
    }

    private static int calculate(int a, int b, MathOperation operation) {
        return operation.operate(a, b);
    }

    private static <T> List<T> filterByValidator(List<T> list, Validator<T> validator) {
        return list.stream()
                .filter(validator::validate)
                .toList();
    }
}
