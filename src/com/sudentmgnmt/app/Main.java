package com.sudentmgnmt.app;
import com.sudentmgnmt.service.StudentService;
import  com.sudentmgnmt.model.Student;
import java.util.Scanner;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("!! Welcome to the Student Management System !!");

        StudentService studentService = new StudentService();
        Scanner sc = new Scanner(System.in);
        int choice;
        System.out.println(" ");

        do {
            System.out.println("This is a menu for Student operation");
            System.out.println("1. Add Student");
            System.out.println("2. Get Student by Id");
            System.out.println("3. Update Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Sort by Marks");
            System.out.println("6. Sort by Names");
            System.out.println("7. Display Students");
            System.out.println("0. Exit");
            System.out.println("Enter your choice");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.println("Enter Student ID");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter Student Name");
                        String name = sc.nextLine();
                        System.out.println("Enter Student age");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter Student Course");
                        String course = sc.nextLine();
                        System.out.println("Enter Student Marks");
                        int marks = sc.nextInt();

                        Student s = new Student(id, name, age, course, marks);
                        studentService.addStudent(s);
                        break;

                    case 2:
                        System.out.println("Enter Student ID");
                        int searchId = sc.nextInt();

                        Student s1 = studentService.getStudent(searchId);
                        System.out.println(s1);
                        break;

                    case 3:
                        System.out.print("Enter ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter new marks: ");
                        int newMarks = sc.nextInt();

                        Student st = studentService.getStudent(updateId);
                        st.setMarks(newMarks);
                        studentService.updateStudent(st);

                        System.out.println("Marks updated!");
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        int removeId = sc.nextInt();

                        studentService.removeStudent(removeId);
                        System.out.println("Student removed!");
                        break;

                    case 5:
                        List<Student> sortedMarks = studentService.getStudentsSortedByMarks();
                        for (Student stu : sortedMarks) {
                            System.out.println(stu);
                        }
                        break;

                    case 6:
                        List<Student>sortedNames = studentService.getStudentsSortedByName();
                        for (Student stu : sortedNames) {
                            System.out.println(stu);
                        }
                        break;

                    case 7:
                        studentService.displayStudents();
                        break;

                    case 0:
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 0);
        sc.close();

    }

}
