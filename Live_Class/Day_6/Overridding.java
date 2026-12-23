
class Animal {
    String name;
    int age;
    int nleg;

    Animal(String name, int age, int nleg) {
        this.name = name;
        this.age = age;
        this.nleg = nleg;
    }

    void makeSound() {
        System.out.println("Animal makes a sound");
    }

    void eat() {
        System.out.println(name + " is eating");
    }

    void sleep() {
        System.out.println(name + " is sleeping");
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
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

    void fetch() {
        System.out.println(name + " is fetching the ball");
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

    void climb() {
        System.out.println(name + " is climbing");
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
class notification {

    protected String res;

    public notification(String res) {
        this.res = res;
    }

    void send(String message) {
        System.out.println("Sending notification to " + res + ": " + message);
    }

}

class EmailNotification extends notification {

    EmailNotification(String recipient) {
        super(recipient);
    }

    @Override
    void send(String message) {
        System.out.println("Sending email to " + res + ": " + message);
    }
}

class WhatsappNotification extends notification {

    WhatsappNotification(String recipient) {
        super(recipient);
    }

    @Override
    void send(String message) {
        System.out.println("Sending whatsapp message to " + res + ": " + message);
    }
}

class SmsNotification extends notification {

    SmsNotification(String recipient) {
        super(recipient);
    }

    @Override
    void send(String message) {
        System.out.println("Sending sms to " + res + ": " + message);
    }
}

public class Overridding {

    public static void main(String[] args) {

       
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
    
        // notification n = new notification("shinit");
        // EmailNotification em = new EmailNotification("shinit");
        // WhatsappNotification w = new WhatsappNotification("shinit");

        // n.send("Hello Shinit");
        // em.send("Hello Shinit");
        // w.send("Hello Shinit");

        // notification[] channels = {
        //     new EmailNotification("shinit@gmail.com"),
        //     new WhatsappNotification("Hi.. shinit"),
        //     new SmsNotification("shinit")
        // };
        // for (notification nn : channels) {
        //     nn.send("Your order is out for delivery");
        // }
    }
}
