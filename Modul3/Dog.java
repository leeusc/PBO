package Modul3;

public class Dog extends Animal{
    public Dog(String name, int age, String food, Gender gender, Alive alive) {
        super(name, age, food, gender, alive);
    }

    @Override
    String printSound() {
        return "gukguk";
    }

    @Override
    boolean isALive() {
        return super.isALive();
    }

    @Override
    String move() {
        return "Dog is walking";
    }

    @Override
    String printData() {
        return super.printData();
    }
}
