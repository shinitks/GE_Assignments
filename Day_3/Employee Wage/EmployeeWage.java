
import java.util.Random;

class Employee {

    Random random = new Random();
    int wagePerHour = 20;
    int fullDayHour = 8;
    int partTimeHour = 8;

    int calculateWage(int hours, boolean attendance) {
        if (attendance) {
            return hours * wagePerHour;
        }
        return 0;
    }

    boolean checkAttendance() {

        int attendance = random.nextInt(2);

        if (attendance == 1) {
            return true;
        } else {
            return false;
        }
    }
}

public class EmployeeWage {

    public static void main(String[] args) {

        Employee employee = new Employee();

        boolean attendance = employee.checkAttendance();
        int dailyWage = employee.calculateWage(employee.fullDayHour, attendance);
        int partTimeWage = employee.calculateWage(employee.partTimeHour, attendance);

        System.out.println("Attendance: " + (attendance ? "Present" : "Absent"));
        System.out.println("Daily Wage: Rs. " + dailyWage);
        System.out.println("Part Time Wage: Rs. " + partTimeWage);
    }
}
