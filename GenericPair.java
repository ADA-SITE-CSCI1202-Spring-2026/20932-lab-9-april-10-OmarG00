public class GenericPair<K, V> {

    private K key;
    private V value;

    public GenericPair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() { return key; }
    public V getValue() { return value; }

    public void setKey(K key) { this.key = key; }
    public void setValue(V value) { this.value = value; }

    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }

    public static void main(String[] args) {
        GenericPair<String, Integer> p1 = new GenericPair<>("Age", 25);
        GenericPair<String, String> p2 = new GenericPair<>("Name", "Alice");
        GenericPair<Integer, Double> p3 = new GenericPair<>(1, 3.14);

        System.out.println("Pair 1: " + p1);
        System.out.println("Pair 2: " + p2);
        System.out.println("Pair 3: " + p3);

        System.out.println("Key: " + p1.getKey() + ", Value: " + p1.getValue());

        p1.setValue(30);
        System.out.println("Updated Pair 1: " + p1);
    }
}