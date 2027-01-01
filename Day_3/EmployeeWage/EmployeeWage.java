
import java.util.Random;

class Employee {

    Random random = new Random();

    int wagePerHour = 20;
    int fullDayHour = 8;
    int partTimeHour = 8;
    int workingDays = 20;
    int maxHours = 100;
    int maxDays = 20;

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

    void calculateMonthlyWage() {
        int workingDays = 0;
        int workingHours = 0;
        int totalWage = 0;

        while (workingDays < maxDays && workingHours < maxHours) {

            workingDays++;

            int attendance = checkAttendance();

            int workingHour = 0;

            switch (attendance) {

                case 1:
                    workingHour = fullDayHour;
                    break;

                case 2:
                    workingHour = partTimeHour;
                    break;

                case 0:
                    workingHour = 0;
                    break;
            }

            workingHours += workingHour;

            int dailyWage = calculateDailyWage(attendance);

            totalWage += dailyWage;

            System.out.println("Day: " + workingDays);
            System.out.println("Working Hours: " + workingHour);
            System.out.println("Daily Wage: Rs. " + dailyWage);
        }

        System.out.println("\nTotal Working Days: " + workingDays);
        System.out.println("Total Working Hours: " + workingHours);
        System.out.println("Total Wage: Rs. " + totalWage);

    }

    int checkAttendance() {
        return random.nextInt(3);
    }
}

public class EmployeeWage {

    public static void main(String[] args) {

        Employee employee = new Employee();

        employee.calculateMonthlyWage();

    }
}
