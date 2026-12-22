

class Avenger {

    // Common responsibilities
    void saveEarth() {
        System.out.println("Saving Earth");
    }

    void helpPeople() {
        System.out.println("Helping people");
    }
}

class SpiderMan extends Avenger {

    String location = "New York";
    String power = "Webbing";

    void usePower() {
        System.out.println("Spiderman uses " + power);
    }

    void showDetails() {
        System.out.println("Spiderman details");
        System.out.println("Spiderman location: " + location);
        System.out.println("Spiderman power: " + power);
    }
}

public class day5_3 {

    public static void main(String[] args) {

        SpiderMan sp = new SpiderMan();

        sp.saveEarth();
        sp.helpPeople();
        sp.showDetails();
        sp.usePower();
    }
}
