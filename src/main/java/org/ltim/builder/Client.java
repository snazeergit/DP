package org.ltim.builder;

public class Client {
    public static void main(String[] args) {

        User user1 = new User.Builder(1, "John Doe")
                .setEmail("jdoe@gmail.com")
                .setPhone("123-456-7890")
                .build();

        User user2 = new User.Builder(1, "John Doe")
                .setEmail("jdoe@gmail.com")
                .build();

        User user3 = new User.Builder(1, "John Doe")
                .setPhone("123-456-7890")
                .build();

        User user4 = new User.Builder(1, "John Doe")
                .build();

        System.out.println(user1);
        System.out.println(user2);
        System.out.println(user3);
        System.out.println(user4);

    }
}
