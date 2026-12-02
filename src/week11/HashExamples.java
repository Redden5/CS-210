package week11;

import java.util.*;

public class HashExamples {
    public static void main(String[] args) {
        Random rand = new Random();
        HashSet<Integer> set = new HashSet<>();
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        LinkedHashMap<Integer, Integer> linkedHashMap = new LinkedHashMap<>();
        Hashtable<Integer, Integer> hashTable = new Hashtable<>();

        int n = 10;
        for (int i = 0; i < n; i++) {
            int randInt = rand.nextInt(n);
            set.add(randInt);
            linkedHashSet.add(randInt);
            hashMap.put(randInt, randInt + 10);
            linkedHashMap.put(randInt, randInt + 15);
            hashTable.put(randInt, randInt + 5);
        }
        System.out.println(set);
        System.out.println(linkedHashSet);
        System.out.println(hashMap);
        System.out.println(linkedHashMap);
        System.out.println(hashTable);

    }
}
