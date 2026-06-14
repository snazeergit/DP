package org.ltim.singleton.solution.clone;

class Singleton implements Cloneable {
    private static Singleton INSTANCE = null;

    private Singleton() {

    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return INSTANCE;
    }

    public static Singleton getInstance() {
        if (INSTANCE == null) {
            return INSTANCE = new Singleton();
        }
        return INSTANCE;
    }
}

public class CloneSolution {
    public static void main(String[] args) throws CloneNotSupportedException {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = (Singleton) s1.clone();

        System.out.println("s1 object hashcode: " + s1.hashCode());
        System.out.println("s2 object hashcode: " + s2.hashCode());
    }
}
