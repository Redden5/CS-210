package week11;

public interface HashMapADT<K extends Comparable<K>, V> {

    void put(K key, V value);
    boolean containsKey(K key);
    boolean containsValue(V value);
    boolean update(K key, V value);
    V get(K key);
    V remove(K key);
    boolean isEmpty();
    int size();

}
