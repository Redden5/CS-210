package week11;

import java.util.HashSet;
import java.util.Objects;
import java.util.Random;

public class CustomObjectHash {
    public static void main(String[] args) {
        HashSet<Person> persons = new HashSet<>();
        Random rand = new Random();
        int n = 1_000_000;
        long begin = System.currentTimeMillis();
        for (int i = 0; i < n; i++) {
            persons.add(new Person("Brandon", rand.nextInt(n)));
        }
        System.out.println(persons.contains(new Person("Brandon12121", 1222)));
        System.out.println(System.currentTimeMillis() - begin);
    }
}

class Person implements Comparable<Person> {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Name: " + name + " Age: " + age;
    }

    @Override
    public boolean equals (Object obj) {
        if (obj instanceof Person) {
            Person person = (Person) obj;
            if (Objects.equals((name+" ").toLowerCase(), (person.name+" ").toLowerCase()) && this.age == person.age) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int hashCode() {
        return (name + " " + age).hashCode();
        //return 5;
    }

    @Override
    public int compareTo(Person o) {
        return (name + " " + age).toLowerCase().compareTo((o.name + " " + o.age).toLowerCase());
    }
}
