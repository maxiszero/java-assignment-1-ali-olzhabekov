public class Main {
    public static void main(String[] args) {

        // Create students
        Student s1 = new Student("Andrei", 20, "ST101");
        Student s2 = new Student("Marat", 21, "ST102");

        // Create teachers
        Teacher t1 = new Teacher("Ivan Petrov", "Mathematics", 10);

        // Create institution
        Institution inst = new Institution("Astana College", "Astana city", 5);

        // Output
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(t1);
        System.out.println(inst);

        // Methods
        s1.study();
        t1.teach();
        inst.info();

        // Comparison
        System.out.println("\nComparing students:");
        System.out.println("Are IDs equal? " + s1.getStudentId().equals(s2.getStudentId()));
    }
}
