package org.ltim.singleton.solution.serialization;


import java.io.*;

class Singleton implements Serializable {
    private static Singleton INSTANCE = null;

    private Singleton() {

    }

    protected Object readResolve() throws ObjectStreamException{
        return Singleton.getInstance();
    }

    public static Singleton getInstance() {
        if (INSTANCE == null) {
            return INSTANCE = new Singleton();
        }
        return INSTANCE;
    }
}

public class SerializationSolution {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = null;
        ObjectOutput outputStream = new ObjectOutputStream(new FileOutputStream("sample.txt"));
        outputStream.writeObject(s1);
        outputStream.close();

        ObjectInput inputStream = new ObjectInputStream(new FileInputStream("sample.txt"));
        s2 = (Singleton) inputStream.readObject();
        inputStream.close();

        System.out.println("s1 object hashcode: " + s1.hashCode());
        System.out.println("s2 object hashcode: " + s2.hashCode());
    }
}
