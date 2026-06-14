package org.ltim.singleton.problem.clone;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

class Singleton implements Cloneable {
    private static Singleton INSTANCE = null;

    private Singleton() {

    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public static Singleton getInstance() {
        if (INSTANCE == null) {
            return INSTANCE = new Singleton();
        }
        return INSTANCE;
    }
}

public class CloneProblem {
    public static void main(String[] args) throws CloneNotSupportedException {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = (Singleton) s1.clone();

        System.out.println("s1 object hashcode: " + s1.hashCode());
        System.out.println("s2 object hashcode: " + s2.hashCode());
    }
}
