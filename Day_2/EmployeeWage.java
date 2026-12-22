import java.util.Random;

class EmployeeWage {

    public static void main(String[] args) {

        
        int wagePerHour = 20;
        int fullDayHour = 8;
        int partTimeHour = 8;

        Random random = new Random();

        int attendance = random.nextInt(3);

        int workingHours;

        if (attendance == 0) {
            workingHours = 0;
            System.out.println("Employee is Absent");
        } else if (attendance == 1) {
            workingHours = fullDayHour;
            System.out.println("Employee is Full Time");
        } else {
            workingHours = partTimeHour;
            System.out.println("Employee is Part Time");
        }

        int wage = workingHours * wagePerHour;

        System.out.println("Daily Wage: " + wage);
    }
}