
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    double cgpa;

    Student(int id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("CGPA: " + cgpa);
        System.out.println("----------------");
    }
}

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter CGPA: ");
                double cgpa = sc.nextDouble();

                students.add(new Student(id, name, cgpa));
                System.out.println("Student Added!");

            } else if (choice == 2) {
                for (Student s : students) {
                    s.display();
                }

            } else if (choice == 3) {
                System.out.print("Enter ID: ");
                int searchId = sc.nextInt();

                boolean found = false;

                for (Student s : students) {
                    if (s.id == searchId) {
                        s.display();
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("Student Not Found!");
                }

            } else if (choice == 4) {
                System.out.println("Thank You!");
                break;

            } else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}
