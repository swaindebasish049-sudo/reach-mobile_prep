package reachMobile.preparation.collectionsPrep;

public class CustomArrayList {
    private Object[] data;
    private int size;

    public CustomArrayList() {
        data = new Object[10];
        size = 0;
    }

    public void add(Object value) {
        ensureCapacity();
        data[size++] = value;
    }

    public void add(int index, Object value) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        ensureCapacity();
        System.arraycopy(data, index, data, index + 1, size - index);
        data[index] = value;
        size++;
    }

    public Object get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        return data[index];
    }

    public int indexOf(Object value) {
        for (int i = 0; i < size; i++) {
            if (data[i].equals(value)) return i;
        }
        return -1;
    }

    public boolean contains(Object value) {
        return indexOf(value) != -1;
    }

    public void addAll(CustomArrayList other) {
        for (int i = 0; i < other.size; i++) {
            add(other.data[i]);
        }
    }

    private void ensureCapacity() {
        if (size == data.length) {
            Object[] newData = new Object[data.length * 2];
            System.arraycopy(data, 0, newData, 0, data.length);
            data = newData;
        }
    }

    public static void main(String[] args) {
        CustomArrayList list = new CustomArrayList();
        list.add("A");
        list.add("B");
        list.add(1, "C");
        System.out.println(list.get(1)); // C
        System.out.println(list.contains("B")); // true
    }
}

