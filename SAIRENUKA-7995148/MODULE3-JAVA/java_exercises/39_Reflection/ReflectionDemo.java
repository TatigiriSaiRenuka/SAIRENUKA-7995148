// Exercise 39: Reflection in Java
// Objective: Use Java Reflection API.

import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.Constructor;

class SampleClass {
    private String name;
    public int value;

    public SampleClass() {
        this.name = "default";
        this.value = 0;
    }

    public SampleClass(String name, int value) {
        this.name  = name;
        this.value = value;
    }

    public String getName() { return name; }
    public void   setName(String name) { this.name = name; }
    public void   printInfo() { System.out.println("SampleClass[name=" + name + ", value=" + value + "]"); }
    private void  secretMethod() { System.out.println("This is a private method!"); }
}

public class ReflectionDemo {
    public static void main(String[] args) throws Exception {
        // Load class by name
        Class<?> clazz = Class.forName("SampleClass");
        System.out.println("Class name: " + clazz.getName());

        // Inspect constructors
        System.out.println("\nConstructors:");
        for (Constructor<?> c : clazz.getConstructors()) {
            System.out.println("  " + c);
        }

        // Create instance via reflection
        Object obj = clazz.getDeclaredConstructor(String.class, int.class)
                          .newInstance("ReflectedObject", 42);

        // Inspect and invoke methods
        System.out.println("\nDeclared Methods:");
        for (Method m : clazz.getDeclaredMethods()) {
            System.out.println("  " + m.getName() + "(" + m.getParameterCount() + " params)");
        }

        // Invoke public method
        Method printInfo = clazz.getMethod("printInfo");
        System.out.println("\nInvoking printInfo():");
        printInfo.invoke(obj);

        // Access and invoke private method
        Method secret = clazz.getDeclaredMethod("secretMethod");
        secret.setAccessible(true);
        System.out.println("\nInvoking private secretMethod():");
        secret.invoke(obj);

        // Access fields
        System.out.println("\nFields:");
        for (Field f : clazz.getDeclaredFields()) {
            f.setAccessible(true);
            System.out.println("  " + f.getName() + " = " + f.get(obj));
        }
    }
}
