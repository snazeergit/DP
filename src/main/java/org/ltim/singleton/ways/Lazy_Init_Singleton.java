package org.ltim.singleton.ways;

public class Lazy_Init_Singleton {
    private static Lazy_Init_Singleton INSTANCE = null;

    private Lazy_Init_Singleton() {

    }
    public static Lazy_Init_Singleton getInstance() {
        if (INSTANCE == null) {
            return INSTANCE = new Lazy_Init_Singleton();
        }
        return INSTANCE;
    }
}
