package week11;

public class KeyValue <K extends Comparable<K>, V> implements Comparable<KeyValue<K, V>> {
    private K key;
    private V value;

    public KeyValue(K key, V value) {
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
    public String toString() {
        return "KeyValue { " + "Key: " + key + " Value: " + value + "}";
    }

    @Override
    public int compareTo(KeyValue<K, V> o) {
        return key.compareTo(o.key);
    }
}
