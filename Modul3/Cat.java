package Modul3;

public class Cat extends Animal {

    public Cat(String name, int age, String food, Gender gender, Alive alive) {
        super(name, age, food, gender, alive);
    }

    @Override
    String printSound() {
        return "Meow";
    }

    @Override
    boolean isALive() {
        return super.isALive();
    }

    @Override
    String move() {
        return "";
    }
}
