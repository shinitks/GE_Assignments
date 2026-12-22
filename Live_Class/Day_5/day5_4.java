
class Animal {

    // Common responsibilities
    void makeSound() {
        System.out.println("Animal making sound");
    }

    void move() {
        System.out.println("Animal is moving");
    }
}

class Dog extends Animal {

    String name = "Simba";
    int nlegs = 4;

    @Override
    void makeSound() {
        System.out.println("dog barked");
    }

    void showDetails() {
        System.out.println(" details");
        System.out.println("name: " + name);
        System.out.println("no of legs: " + nlegs);

    }
}

public class day5_4 {

    public static void main(String[] args) {

        Dog sp = new Dog();

        sp.makeSound();
        sp.move();
        sp.showDetails();
    }
}
