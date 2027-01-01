import java.util.Random;

class Employee {

    Random random = new Random();

    int wagePerHour = 20;
    int fullDayHour = 8;
    int partTimeHour = 8;

    int calculateWage(int attendance) {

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

    int checkAttendance() {
        return random.nextInt(3);
    }
}

public class EmployeeWage {

    public static void main(String[] args) {

        Employee employee = new Employee();

        int attendance = employee.checkAttendance();

        int wage = employee.calculateWage(attendance);

        if (attendance == 0) {
            System.out.println("Employee is Absent");
        } else if (attendance == 1) {
            System.out.println("Employee is Present (Full-time)");
        } else {
            System.out.println("Employee is Present (Part-time)");
        }

        System.out.println("Daily Wage: Rs. " + wage);
    }
}