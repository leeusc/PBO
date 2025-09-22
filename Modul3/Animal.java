package Modul3;

public abstract class Animal {
    String name;
    int age;
    String food;
    Gender gender;
    Alive alive;

    public Animal(String name, int age, String food, Gender gender, Alive alive) {
        this.name = name;
        this.age = age;
        this.food = food;
        this.gender = gender;
        this.alive = alive;
    }

    abstract String printSound();

    boolean isALive() {
        return alive == Alive.ALIVE;
    }

    abstract String move();

    String printData() {
        return "Animal{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", food='" + food + '\'' +
                ", gender=" + gender +
                ", alive=" + alive +
                '}';
    }
}
