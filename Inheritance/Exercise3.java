package Inheritance;

class Fruit {
    String name;
    String taste;
    double size;

    void eat() {
        System.out.println("Fruit Name : " + name);
        System.out.println("Taste      : " + taste);
        System.out.println("Size       : " + size);
    }
}

class Apple extends Fruit {

    void eat() {
        name = "Apple";
        taste = "Sweet";
        size = 10.4;

        System.out.println("Fruit Name : " + name);
        System.out.println("Taste      : " + taste);
        System.out.println("Size       : " + size);
    }
}

class Orange extends Fruit {

    void eat() {
        name = "Orange";
        taste = "Sour";
        size = 12.3;

        System.out.println("Fruit Name : " + name);
        System.out.println("Taste      : " + taste);
        System.out.println("Size       : " + size);
    }
}

public class Exercise3 {
    public static void main(String[] args) {

        Fruit f1 = new Apple();
        Fruit f2 = new Orange();

        f1.eat();
        System.out.println();

        f2.eat();
    }
}