package Modul3;

public class Duck extends Animal{
    public Duck(String name, int age, String food, Gender gender, Alive alive) {
        super(name, age, food, gender, alive);
    }

    @Override
    String printSound() {
        return "WekWekWek";
    }

    @Override
    boolean isALive() {
        return false;
    }

    @Override
    String move() {
        return "";
    }
}
