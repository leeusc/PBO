package Kuis1;

import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ObjectApp {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Object3D> list = new ArrayList<>();
    public static void main(String[] args) {
        int choice = -1;

        while (choice != 0){
            System.out.println("\nMenu: ");
            System.out.println("1. Add new 3D object");
            System.out.println("2. Print All");
            System.out.println("0. Exit ");
            System.out.print("Enter: ");
            choice = sc.nextInt();

            switch (choice){
                case 1:
                    options();
                    break;

                case 2:
                    printAll();
                    break;
                case 0:
                    System.out.println("Thankyou");
                default:
                    System.out.println("Exit");
            }
        }
    }

    static void options(){
        System.out.println("1. Sphere");
        System.out.println("2. Cylinder");
        System.out.println("3. Cuboid");
        System.out.println("4. Cube");
        int choice = sc.nextInt();
        switch (choice){
            case 1: {
                Object3D sphere = new Sphere();
                sphere.shapeName();
                System.out.print("Enter radius: ");
                int radius = sc.nextInt();
                sphere.setVolume(Object.SPHERE, radius);
                sphere.setSurfaceArea(Object.SPHERE, radius);
                list.add(sphere);
                System.out.println(sphere.getObjectName() + " is successfully added");
                break;
            }
            case 2: {
                Object3D cylinder = new Cylinder();
                cylinder.shapeName();
                System.out.print("Enter radius: ");
                int radius = sc.nextInt();
                System.out.print("Enter height: ");
                int height = sc.nextInt();
                cylinder.setVolume(radius, height);
                cylinder.setSurfaceArea(radius, height);
                list.add(cylinder);
                break;
            }
            case 3: {
                Object3D cuboid = new Cuboid();
                cuboid.shapeName();
                System.out.print("Enter width: ");
                int width = sc.nextInt();
                System.out.print("Enter height: ");
                int height = sc.nextInt();
                System.out.print("Enter length: ");
                int length = sc.nextInt();
                cuboid.setSurfaceArea(width, height, length);
                cuboid.setVolume(width, height, length);
                list.add(cuboid);
                break;
            }
            case 4: {
                Object3D cube = new Cube();
                cube.shapeName();
                System.out.print("Enter Side: ");
                int side = sc.nextInt();
                cube.setVolume(Object.CUBE, side);
                cube.setSurfaceArea(Object.CUBE, side);
                list.add(cube);
                break;
            }
        }
    }

    static void printAll(){
        if (list.isEmpty()){
            System.out.println("List is empty");
            return;
        }
        for (Object3D o: list){
            System.out.println("Name: " + o.getObjectName() + ", Volume: " + o.getVolume() + ", Surface Area: " + o.getSurfaceArea());
        }
    }
}

abstract class Object3D {
    Object objectName;
    private int volume;
    private int surfaceArea;

    abstract void shapeName();

    public void setObjectName(Object objectName) {
        this.objectName = objectName;
    }

    public Object getObjectName() {
        return objectName;
    }

    public int getSurfaceArea(){
        return surfaceArea;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(Object object, int n){
        if (object.equals(Object.SPHERE)){
            this.volume = (int) ((double) 4/3 * Math.PI * n * n * n);
        }else if (object.equals(Object.CUBE)){
            this.volume = n * n * n;
        }
    }

    public void setVolume(int radius, int height){
        this.volume = (int) (Math.PI * radius * radius * height);
    }

    public void setVolume(int width, int height, int length){
        this.volume = width * height * length;
    }

    public void setSurfaceArea(Object object, int n){
        if (object.equals(Object.SPHERE)){
            this.surfaceArea = (int) (4 * Math.PI * n * n);
        }else if (object.equals(Object.CUBE)){
            this.surfaceArea = 6 * n * n;
        }
    }

    public void setSurfaceArea(int radius, int height){
        this.surfaceArea = (int) (2 * Math.PI * radius * radius + 2 * Math.PI * radius * height);
    }

    public void setSurfaceArea(int width, int height, int length){
        this.surfaceArea = 2 * (length * width + width * height + length * height);
    }
}


class Sphere extends Object3D{

    @Override
    public void shapeName() {
        super.setObjectName(Object.SPHERE);
    }
}

class Cylinder extends Object3D{

    @Override
    public void shapeName() {
        super.setObjectName(Object.CYLINDER);
    }
}

class Cuboid extends Object3D{

    @Override
    public void shapeName() {
        super.setObjectName(Object.CUBOID);
    }
}

class Cube extends Object3D{

    @Override
    public void shapeName() {
        super.setObjectName(Object.CUBE);
    }
}