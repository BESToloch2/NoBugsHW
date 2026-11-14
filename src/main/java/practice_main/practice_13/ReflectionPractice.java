package practice_main.practice_13;

import java.lang.reflect.Field;

public class ReflectionPractice {




    public static class User {
        private String name;
        private int age;

        public User(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }

    public static void printObjectField(Object object) throws IllegalAccessException {
        for (Field field : object.getClass().getDeclaredFields()){
            field.setAccessible(true);
            System.out.println(field.getName() + " = " + field.get(object));
        }
    }



    public static void main (String[] args) throws IllegalAccessException {
        User user = new User("Alex", 28);

        printObjectField(user);
    }
}

