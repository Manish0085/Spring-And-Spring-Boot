package org.example;


/*
This class can't be annotated as @Component
Beacuse we have primitives in this class as the instance and when the spring will
go to manage this class from where the values of these primitives will come?
 */
public class User {

    private String name;
    private int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
