import java.util.Random;

class Employee {

    Random random = new Random();

    void checkAttendance() {

        int attendance = random.nextInt(2);

        if (attendance == 1) {
            System.out.println("Employee is Present");
        } else {
            System.out.println("Employee is Absent");
        }
    }
}

public class EmployeeWage {

    public static void main(String[] args) {

        Employee employee = new Employee();

        employee.checkAttendance();
    }
}