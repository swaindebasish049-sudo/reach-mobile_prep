package reachMobile.preparation.genericPrep;

import java.util.Objects;

public class GenericPair<K, V> {
    private final K key;
    private final V value;

    public GenericPair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GenericPair<?, ?> pair = (GenericPair<?, ?>) o;
        return Objects.equals(key, pair.key) && Objects.equals(value, pair.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }

    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }

    public static void main(String[] args) {
        GenericPair<String, Integer> pair1 = new GenericPair<>("Age", 25);
        GenericPair<String, Integer> pair2 = new GenericPair<>("Age", 25);
        System.out.println(pair1);
        System.out.println("Equals: " + pair1.equals(pair2));
    }
}

