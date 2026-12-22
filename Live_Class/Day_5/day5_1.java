
class Locker {

    private int money;

    public Locker(int money) {
        this.money = money;
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        if (money >= 0) {
            this.money = money;
        } else {
            System.out.println("Invalid amount");
        }
    }

    public int deposit(int amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount");

        } else {
            money = money + amount;

        }
        return money;
    }

    public int withdraw(int amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount <= money) {
            money = money - amount;
            return money;
        } else {
            System.out.println("Insufficient balance");
        }
        return money;
    }

    public int checkBalance() {
        return money;
    }
}

public class day5_1 {

    public static void main(String[] args) {

        Locker locker = new Locker(5000);

        System.out.println("before deposit " + locker.checkBalance());
        locker.deposit(5000);
        System.out.println("after deposit " + locker.checkBalance());
        locker.withdraw(500);
        System.out.println("final balance " + locker.checkBalance());

    }
}
