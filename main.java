abstract class Course {
    String courseCode;
    String title;
    int credits;

    Course(String code, String title, int credits) {
        this.courseCode = code;
        this.title = title;
        this.credits = credits;
    }

    // Abstract method
    abstract void enrollStudent(int students);

    // Display details
    void display() {
        System.out.println("Course Code: " + courseCode);
        System.out.println("Title: " + title);
        System.out.println("Credits: " + credits);
    }
}

// IT Course
class ITCourse extends Course {
    ITCourse(String code, String title, int credits) {
        super(code, title, credits);
    }

    void enrollStudent(int students) {
        if(students <= 60)
            System.out.println("IT Course: " + students + " students enrolled");
        else
            System.out.println("IT Course Full!");
    }
}

// Mechanical Course
class MechanicalCourse extends Course {
    MechanicalCourse(String code, String title, int credits) {
        super(code, title, credits);
    }

    void enrollStudent(int students) {
        if(students <= 40)
            System.out.println("Mechanical Course: " + students + " students enrolled");
        else
            System.out.println("Mechanical Course Full!");
    }
}

public class Main {
    public static void main(String[] args) {

        Course c1 = new ITCourse("IT101", "Programming", 4);
        Course c2 = new MechanicalCourse("ME201", "Thermodynamics", 3);

        c1.display();
        c1.enrollStudent(50);

        System.out.println();

        c2.display();
        c2.enrollStudent(45);
    }
}
