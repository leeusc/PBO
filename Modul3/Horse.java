package Modul3;

public class Horse extends Animal{
    public Horse(String name, int age, String food, Gender gender, Alive alive) {
        super(name, age, food, gender, alive);
    }

    @Override
    String printSound() {
        return "hrhrhhr";
    }

    @Override
    boolean isALive() {
        return super.isALive();
    }

    @Override
    String move() {
        return "Horse is running";
    }
}
