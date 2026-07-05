import dao.StudentDAO;
import model.Student;
import java.util.List;
import java.util.Scanner;

public class StudentManagementApp {
    private static final StudentDAO studentDAO = new StudentDAO();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("===============================================");
        System.out.println("      WELCOME TO STUDENT MANAGEMENT SYSTEM      ");
        System.out.println("===============================================");
        
        while (true) {
            showMenu();
            System.out.print("Enter choice (1-6): ");
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1": createStudent(); break;
                case "2": listStudents(); break;
                case "3": findStudent(); break;
                case "4": updateStudent(); break;
                case "5": deleteStudent(); break;
                case "6": 
                    System.out.println("Exiting system. Goodbye!");
                    System.exit(0);
                default: 
                    System.out.println("Invalid choice! Please select 1-6.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Add New Student (CREATE)");
        System.out.println("2. View All Students (READ)");
        System.out.println("3. Find Student by ID (READ)");
        System.out.println("4. Edit Student Details (UPDATE)");
        System.out.println("5. Remove Student Record (DELETE)");
        System.out.println("6. Exit");
    }

    private static void createStudent() {
        System.out.println("\n--- CREATE NEW STUDENT RECORD ---");
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter Email Address: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) {
            System.out.println("Email cannot be empty!");
            return;
        }

        int age;
        try {
            System.out.print("Enter Age: ");
            age = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid age format. Registration aborted.");
            return;
        }

        System.out.print("Enter Course: ");
        String course = scanner.nextLine().trim();
        if (course.isEmpty()) {
            System.out.println("Course cannot be empty!");
            return;
        }

        double gpa;
        try {
            System.out.print("Enter GPA (0.0 - 4.0): ");
            gpa = Double.parseDouble(scanner.nextLine().trim());
            if (gpa < 0.0 || gpa > 4.0) {
                System.out.println("GPA must be between 0.0 and 4.0. Registration aborted.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid GPA format. Registration aborted.");
            return;
        }

        Student student = new Student(name, email, age, course, gpa);
        if (studentDAO.addStudent(student)) {
            System.out.println("Student registered successfully!");
        } else {
            System.out.println("Failed to register student (Email might be duplicate).");
        }
    }

    private static void listStudents() {
        System.out.println("\n--- STUDENT REGISTER (READ ALL) ---");
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No records found.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    private static void findStudent() {
        System.out.println("\n--- SEARCH STUDENT BY ID ---");
        int id;
        try {
            System.out.print("Enter Student ID: ");
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
            return;
        }

        Student student = studentDAO.getStudentById(id);
        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- UPDATE STUDENT DETAILS ---");
        int id;
        try {
            System.out.print("Enter Student ID to edit: ");
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
            return;
        }

        Student student = studentDAO.getStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Current Info: " + student);
        
        System.out.print("Enter New Name (leave blank to keep current): ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) student.setName(name);

        System.out.print("Enter New Email (leave blank to keep current): ");
        String email = scanner.nextLine().trim();
        if (!email.isEmpty()) student.setEmail(email);

        System.out.print("Enter New Age (leave blank to keep current): ");
        String ageInput = scanner.nextLine().trim();
        if (!ageInput.isEmpty()) {
            try {
                student.setAge(Integer.parseInt(ageInput));
            } catch (NumberFormatException e) {
                System.out.println("Invalid age format. Keeping current age.");
            }
        }

        System.out.print("Enter New Course (leave blank to keep current): ");
        String course = scanner.nextLine().trim();
        if (!course.isEmpty()) student.setCourse(course);

        System.out.print("Enter New GPA (leave blank to keep current): ");
        String gpaInput = scanner.nextLine().trim();
        if (!gpaInput.isEmpty()) {
            try {
                double gpa = Double.parseDouble(gpaInput);
                if (gpa >= 0.0 && gpa <= 4.0) {
                    student.setGpa(gpa);
                } else {
                    System.out.println("GPA must be between 0.0 and 4.0. Keeping current GPA.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid GPA format. Keeping current GPA.");
            }
        }

        if (studentDAO.updateStudent(student)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Failed to update student.");
        }
    }

    private static void deleteStudent() {
        System.out.println("\n--- DELETE STUDENT RECORD ---");
        int id;
        try {
            System.out.print("Enter Student ID to delete: ");
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
            return;
        }

        Student student = studentDAO.getStudentById(id);
        if (student == null) {
            System.out.println("Record not found.");
            return;
        }

        System.out.print("Are you sure you want to delete ID " + id + " (" + student.getName() + ")? (Y/N): ");
        String confirm = scanner.nextLine().trim();
        
        if (confirm.equalsIgnoreCase("Y")) {
            if (studentDAO.deleteStudent(id)) {
                System.out.println("Student record deleted successfully.");
            } else {
                System.out.println("Failed to delete record.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
}
