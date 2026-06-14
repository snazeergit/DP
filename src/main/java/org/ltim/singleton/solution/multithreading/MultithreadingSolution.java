package org.ltim.singleton.solution.multithreading;

class Singleton {
    private static Singleton INSTANCE = null;

    private Singleton() {
    }

    public static Singleton getInstance() {
        if (INSTANCE == null) {
            synchronized (Singleton.class){
                if (INSTANCE == null) {
                    return INSTANCE = new Singleton();
                }
            }
        }
        return INSTANCE;
    }
}

public class MultithreadingSolution implements Runnable {
    public static void main(String[] args) {
        System.out.println("s1 object hashcode: " + Singleton.getInstance().hashCode());
        System.out.println("s2 object hashcode: ");
        MultithreadingSolution m1 = new MultithreadingSolution();
        Thread t1 = new Thread(m1);
        Thread t2 = new Thread(m1);
        Thread t3 = new Thread(m1);
        t1.start();
        t2.start();
        t3.start();
    }

    @Override
    public void run() {
        System.out.println(Singleton.getInstance().hashCode());
    }
}
