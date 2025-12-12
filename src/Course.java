import java.util.ArrayList;

public class Course {
    private String courseName;
    private Teacher teacher;
    private ArrayList<Student> students = new ArrayList<>();

    public Course(String courseName, Teacher teacher) {
        this.courseName = courseName;
        this.teacher = teacher;
    }

    public void addStudent(Student student) {
        students.add(student);
        System.out.println(student.getName() + " has been added to the course " + courseName);
    }

    public void showStudents() {
        System.out.println("Students enrolled in " + courseName + ":");
        for (Student s : students) {
            System.out.println("- " + s.getName());
        }
    }

    @Override
    public String toString() {
        return "Course{name='" + courseName + "', teacher='" + teacher.getName() + "'}";
    }
}
