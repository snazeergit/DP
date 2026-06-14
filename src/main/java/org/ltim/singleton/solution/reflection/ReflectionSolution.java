package org.ltim.singleton.solution.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

class Singleton {
    private static Singleton INSTANCE = null;

    private Singleton() {
        if (INSTANCE != null) {
            throw new RuntimeException("Singleton object is already instantiated");
        }
    }

    public static Singleton getInstance() {
        if (INSTANCE == null) {
            return INSTANCE = new Singleton();
        }
        return INSTANCE;
    }
}

public class ReflectionSolution {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Singleton s1 =Singleton.getInstance();
        Singleton s2 = null;
        Constructor<Singleton> constructor =
                Singleton.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        s2 = constructor.newInstance();
        System.out.println("s1 object hashcode: " + s1.hashCode());
        System.out.println("s2 object hashcode: " + s2.hashCode());
    }
}
