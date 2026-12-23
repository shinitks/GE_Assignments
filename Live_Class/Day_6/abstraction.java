
abstract class shape {

    private String name;

    shape(String name) {
        this.name = name;
    }

    abstract double area();


}

class circle extends shape {

    double radius;

    public circle(String name, double r) {
        super(name);
        this.radius = r;
    }

    @Override
    double area() {
          double r=Math.PI * (radius * radius);
System.err.printf("Area of a circle with radius %.2f: %.2f%n", radius, r);
          return r;
    }
}
class reactangle extends shape {

    double l;
    double b;

    public reactangle(String name, double l,double b) {
        super(name);
        this.l = l;
        this.b=b;
    }

    @Override
    double area() {
System.err.printf("Area of a rectangle with length %.2f and breadth %.2f = %.2f%n", l, b, (double) l * b);        return l*b;
    }
}

abstract class Animal {
    String name;
    int age;
    int nleg;

    Animal(String name, int age, int nleg) {
        this.name = name;
        this.age = age;
        this.nleg = nleg;
    }

    abstract void makeSound() ;


    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Number of legs: " + nleg);
    }
}

class Dog extends Animal {

    Dog(String name, int age) {
        super(name, age, 4);
    }

    @Override
    void makeSound() {
        System.out.println("Dog: Bow Bow");
    }

}

class Cat extends Animal {

    Cat(String name, int age) {
        super(name, age, 4);
    }

    @Override
    void makeSound() {
        System.out.println("Cat: Meow Meow");
    }

    
}

class Bird extends Animal {

    Bird(String name, int age) {
        super(name, age, 2);
    }

    @Override
    void makeSound() {
        System.out.println("Bird: ki ki");
    }

    void fly() {
        System.out.println(name + " is flying");
    }
}
public class abstraction {
public static void main(String[] args){
    // circle c=new circle("circle",5);
    //  reactangle r=new reactangle("circle",5,10);

    // c.area();
    // r.area();

    
        Dog dog = new Dog("Dog", 3);
        Cat cat = new Cat("Cat", 2);
        Bird bird = new Bird("Bird", 1);

        dog.displayInfo();
        dog.makeSound();
        

        System.out.println();

        cat.displayInfo();
        cat.makeSound();
        
        System.out.println();

        bird.displayInfo();
        bird.makeSound();
}
}
