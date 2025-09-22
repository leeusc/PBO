package Modul3;

import static Modul3.Alive.ALIVE;
import static Modul3.Alive.DEAD;
import static Modul3.Gender.FEMALE;
import static Modul3.Gender.MALE;

// VAREL AURELIUS SETIAWAN - 1124053

public class AnimalApp {

    public static void main(String[] args) {
        Animal dog1 = new Dog("mimi", 2, "Dog food", MALE, ALIVE);
        Animal cat1 = new Cat("mawmaw", 3, "Cat food", FEMALE, DEAD);

        System.out.println(dog1.printSound());
        System.out.println(dog1.printData());
        System.out.println(cat1.printData());
        System.out.println(dog1.isALive());
        System.out.println(dog1.move());
        System.out.println(dog1.printSound());
    }
}
