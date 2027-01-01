
import java.util.Random;

class Employee {

    Random random = new Random();

    int wagePerHour = 20;
    int fullDayHour = 8;
    int partTimeHour = 8;
    int workingDays = 20;

    int calculateDailyWage(int attendance) {

        switch (attendance) {

            case 0:
                return 0;

            case 1:
                return wagePerHour * fullDayHour;

            case 2:
                return wagePerHour * partTimeHour;

            default:
                return 0;
        }
    }

    int calculateMonthlyWage() {

        int totalWage = 0;

        for (int day = 1; day <= workingDays; day++) {

            int attendance = checkAttendance();
            int dailyWage = calculateDailyWage(attendance);

            totalWage += dailyWage;
        }

        return totalWage;
    }

    int checkAttendance() {
        return random.nextInt(3);
    }
}

public class EmployeeWage {

    public static void main(String[] args) {

        Employee employee = new Employee();

        int monthlyWage = employee.calculateMonthlyWage();

        System.out.println("Monthly Wage: Rs. " + monthlyWage);
    }
}
