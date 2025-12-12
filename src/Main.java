import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        // Pre-added students (можешь удалить)
        students.add(new Student("Andrei", 20, "ST101"));
        students.add(new Student("Marat", 21, "ST102"));

        Teacher t1 = new Teacher("Ivan Petrov", "Java Programming", 10);
        Course javaCourse = new Course("Java Programming", t1);

        while (true) {
            System.out.println("\n===== МЕНЮ =====");
            System.out.println("1. Добавить студента");
            System.out.println("2. Записать студента на Java курс");
            System.out.println("3. Показать всех студентов");
            System.out.println("4. Показать список студентов на Java курсе");
            System.out.println("5. Выйти");
            System.out.print("Выберите пункт: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // убрать лишний Enter

            switch (choice) {

                case 1: // Добавить студента
                    System.out.print("Введите имя студента: ");
                    String name = scanner.nextLine();

                    System.out.print("Введите возраст студента: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    String newId = "ST" + (100 + students.size() + 1);

                    Student newStudent = new Student(name, age, newId);
                    students.add(newStudent);

                    System.out.println("Студент добавлен: " + newStudent);
                    break;

                case 2: // Записать на курс
                    System.out.print("Введите имя студента для записи: ");
                    String nameToEnroll = scanner.nextLine();

                    Student found = null;
                    for (Student s : students) {
                        if (s.getName().equalsIgnoreCase(nameToEnroll)) {
                            found = s;
                            break;
                        }
                    }

                    if (found != null) {
                        javaCourse.addStudent(found);
                    } else {
                        System.out.println("Студент не найден!");
                    }
                    break;

                case 3: // Показать всех студентов
                    System.out.println("\n--- Список студентов ---");
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 4: // Показать студентов курса
                    javaCourse.showStudents();
                    break;

                case 5: // Выход
                    System.out.println("Завершение программы...");
                    return;

                default:
                    System.out.println("Неверный пункт меню!");
            }
        }
    }
}
