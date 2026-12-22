
class Temp {

    private int t;

    Temp(int t) {
        this.t = t;
    }

    public int getTemp() {
        return t;
    }

    public void setTemp(int t) {
        if (t >= -50 && t <= 100) {
            this.t = t;
        } else {
            System.out.println("Invalid Temp!");
        }
    }

    public void increaseTemp(int value) {
        t += value;
    }

    public void decreaseTemp(int value) {
        t -= value;
    }
}

public class day5_2 {

    public static void main(String[] args) {

        Temp temp = new Temp(25);

        System.out.println("Temp before update "
                + temp.getTemp() + "°C");

        temp.setTemp(35);

        System.out.println("Temp after update "
                + temp.getTemp() + "°C");

        temp.decreaseTemp(5);

        System.out.println("Final Temp "
                + temp.getTemp() + "°C");
    }
}
