// Exercise 29: Records (Java 16+)
// Objective: Use the record keyword for immutable data structures.

import java.util.List;
import java.util.stream.Collectors;

record Person(String name, int age) {
    // Compact constructor for validation
    Person {
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative");
        name = name.trim();
    }

    // Custom method in record
    String greeting() {
        return "Hi, I'm " + name + " and I'm " + age + " years old.";
    }
}

public class RecordsDemo {
    public static void main(String[] args) {
        Person p1 = new Person("Alice", 30);
        Person p2 = new Person("Bob", 25);
        Person p3 = new Person("Charlie", 17);
        Person p4 = new Person("Diana", 45);
        Person p5 = new Person("Eve", 22);

        System.out.println(p1);
        System.out.println(p1.greeting());
        System.out.println("Name: " + p1.name() + ", Age: " + p1.age());

        List<Person> people = List.of(p1, p2, p3, p4, p5);

        System.out.println("\nAll people:");
        people.forEach(System.out::println);

        System.out.println("\nAdults (age >= 18):");
        List<Person> adults = people.stream()
                .filter(p -> p.age() >= 18)
                .collect(Collectors.toList());
        adults.forEach(p -> System.out.println("  " + p.name() + ", age " + p.age()));
    }
}
