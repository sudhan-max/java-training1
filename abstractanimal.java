
abstract class abstractanimal {

    void eat() {
        System.out.println("Eating...");
    }

    @SuppressWarnings("unused")
    abstract void sound();
}

class Dog extends abstractanimal {

    @Override
    void sound() {
        System.out.println("Barking...");
    }
}

class Cat extends abstractanimal {

    @Override
    void sound() {
        System.out.println("Meowing...");
    }
}

class Main {

    public static void main(String[] args) {

        Dog d = new Dog();
        d.eat();
        d.sound();

        Cat c = new Cat();
        c.eat();
        c.sound();
    }
}
