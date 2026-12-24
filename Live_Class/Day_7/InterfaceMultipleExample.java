interface Student {
    void displayDetails();
}

interface Exam {
    void writeExam();
}

interface Sports {
    void playSports(String item);
}

class CollegeStudent implements Student, Exam, Sports {
    private String name;
    

    public CollegeStudent(String name) {
        this.name=name;
    }

    @Override
    public void displayDetails() {
        System.out.println("Student Name: "+name);
    }

    @Override
    public void writeExam() {
        System.out.println("Writing examination.....");
    }

    @Override
    public void playSports(String item) {
        System.out.println("Playing "+item+".....");
    }
}

public class InterfaceMultipleExample {

    public static void main(String[] args) {

        CollegeStudent s = new CollegeStudent("Rahul");

        Student st = s;
        st.displayDetails();

        Exam ex = s;
        ex.writeExam();

        Sports sp = s;
        sp.playSports("Cricket");
    }
}