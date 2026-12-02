package week11;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;

public class HashMapCustom <K extends Comparable<K>, V> implements HashMapADT<K, V> {

    private final static int DEFAULT_CAPACITY = 17; //prime number
    private final static double DEFAULT_LOAD_FACTOR = 0.75; //prime number
    ArrayList<TreeSet<KeyValue>> hashMap;
    int count;

    public HashMapCustom() {
        hashMap = new ArrayList<TreeSet<KeyValue>>();
        for (int i = 0; i < DEFAULT_CAPACITY; i++) {
            hashMap.add(new TreeSet<KeyValue>());
        }
        count = 0;
    }

    @Override
    public void put(K key, V value) {
        int index = key.hashCode() % hashMap.size();
        hashMap.get(index).add( new KeyValue(key, value));
        count++;
        if (count / ((double)hashMap.size()) > DEFAULT_LOAD_FACTOR) {
            rehash();
        }
    }

    private void rehash() {
        int newCapacity = hashMap.size() * 2;
        int primeCapacity = getNextPrime(newCapacity);
        ArrayList<TreeSet<KeyValue>> tempHashMap = new ArrayList<TreeSet<KeyValue>>();
        for (int i = 0; i < primeCapacity; i++) {
            tempHashMap.add(new TreeSet<KeyValue>());
        }
        for (int i = 0; i < hashMap.size(); i++) {
            Iterator<KeyValue> set = hashMap.get(i).iterator();
            while (set.hasNext()) {
                KeyValue keyValue = set.next();
                tempHashMap.get(keyValue.getKey().hashCode() % primeCapacity).add(keyValue);
            }
        }
        hashMap = tempHashMap;

    }

    private int getNextPrime(int newCapacity) {
        while(true) {
            if (checkPrime(newCapacity)) {
                return newCapacity;
            } else {
                newCapacity++;
            }
        }
    }

    private boolean checkPrime(int newCapacity) {//O(sqrt(n))
        double upperBound = Math.sqrt((double) newCapacity);
        for (int i = 2; i < upperBound; i++) {
            if (newCapacity % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean containsKey(K key) {
        return false;
    }

    @Override
    public boolean containsValue(V value) {
        return false;
    }

    @Override
    public boolean update(K key, V value) {
        return false;
    }

    @Override
    public V get(K key) {
        return null;
    }

    @Override
    public V remove(K key) {
        return null;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public int size() {
        return 0;
    }
}
