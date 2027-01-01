
import java.util.Random;

class EmployeeWage {

    public static void main(String[] args) {

        int wagePerHour = 20;
        int fullDayHour = 8;

        Random random = new Random();

        int maxHours = 100;
        int maxDays = 20;

        int workingDays = 0;
        int workingHours = 0;
        int totalWage = 0;
        while (workingDays < maxDays
                && workingHours < maxHours) {

            workingDays++;

            int attendance = random.nextInt(2);

            int workingHour;

            switch (attendance) {

                case 1:
                    workingHour = fullDayHour;
                    break;

                case 0:
                    workingHour = 0;
                    break;

                default:
                    workingHour = 0;
            }

            workingHours += workingHour;

            int dailyWage = workingHour * wagePerHour;

            totalWage += dailyWage;

            System.out.println("Day: " + workingDays);
            System.out.println("Working Hours: " + workingHour);
            System.out.println("Daily Wage: Rs. " + dailyWage);
        }

        System.out.println("\nTotal Working Days: " + workingDays);
        System.out.println("Total Working Hours: " + workingHours);
        System.out.println("Total Wage: Rs. " + totalWage);

    }
}
