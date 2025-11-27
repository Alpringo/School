package School;
import java.util.*;
//-----------MGA CONSTRUCTORS------------
class Course {
    String name;
    ArrayList<String> subjects;

    public Course(String name, ArrayList<String> subjects) {
        this.name = name;
        this.subjects = subjects;
    }
}

class Student {
    String name;
    String studentId;
    String year;
    Course enrolledCourse;

    public Student(String name, String studentId, String year) {
        this.name = name;
        this.studentId = studentId;
        this.year = year;
        this.enrolledCourse = null;
    }

    public void updateInfo(String newName, String newYear) {
        this.name = newName;
        this.year = newYear;
        System.out.println("Student info updated successfully!");
    }

//------------------------------------------------------------------

    public void viewDetails() {
        System.out.println("\n--- STUDENT DETAILS ---");
        System.out.println("Name: " + name);
        System.out.println("Student ID: " + studentId);
        System.out.println("Year: " + year);
        if (enrolledCourse != null) {
            System.out.println("Enrolled Course: " + enrolledCourse.name);
            System.out.println("Subjects: " + enrolledCourse.subjects);
        } else {
            System.out.println("No course enrolled yet.");
        }
    }

    public void printRAF() {
        //raf code
    }
}

//MAIN CLASS--------
public class OnlineEnrollmentSystem {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Course> courses = new ArrayList<>();
    static Student userStudent = null;

//-----MAIN METHOD-----
    public static void main(String[] args) {
        initializeCourses();
        mainMenu();
    }
//---------------------

    static void initializeCourses() { //pwede gawing diff subjects per year if masipag kayo
        courses.add(new Course("BSIT", new ArrayList<>(Arrays.asList("Computer Programming", "Quantitative Methods", "Database Systems"))));
        courses.add(new Course("Tourism", new ArrayList<>(Arrays.asList("Tourism Principles", "Hotel Management", "Travel Marketing"))));
        courses.add(new Course("Criminology", new ArrayList<>(Arrays.asList("Criminal Law", "How to Email", "Ethics"))));
        courses.add(new Course("Nursing", new ArrayList<>(Arrays.asList("Anatomy & Physiology", "Nursing Fundamentals", "Pharmacology"))));
    }

    static void mainMenu() {
        while (true) {
            System.out.println("\n===== SCHOOL ONLINE ENROLLMENT SYSTEM =====");
            if (userStudent == null) {
                System.out.println("1. Register as a New Student");
            } else {
                System.out.println("1. Update Student Info / Manage Enrollment");
            }
            System.out.println("2. Browse Available Courses");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            if (userStudent == null) {
                switch (choice) {
                    case "1": 
                        registerStudent(); 
                        break;
                    case "2": 
                        browseCourses(); 
                        break;
                    case "0": 
                        System.out.println("Exiting program. Please pay in person to finalize enrollment."); 
                        return;
                    default: 
                        System.out.println("Invalid choice.");
                }
            } else {
                switch (choice) {
                    case "1": 
                        studentManagementMenu(); 
                        break;
                    case "2": 
                        browseCourses(); 
                        break;
                    case "0": 
                        System.out.println("Exiting program. Please pay in person to finalize enrollment."); 
                        return;
                    default: 
                        System.out.println("Invalid choice.");
                }
            }
        }
    }

    static void registerStudent() {
    Random r = new Random();
    System.out.print("Enter Full Name: ");
    String name = sc.nextLine();
    int rNumber = r.nextInt(100000) + 900000; //para sure na 6 random numbers lagi after 02000
    String studentId = "02000" + rNumber; 
    String year = chooseYear();
    userStudent = new Student(name, studentId, year);
    System.out.println("Student registered successfully! \nYour student ID: " + studentId);

    ChangeCourse();
}


    static void studentManagementMenu() {
        while (true) {
            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. Update Student Info");
            System.out.println("2. View Student Details");
            System.out.println("3. Enroll in a Course / Change Course");
            System.out.println("4. Print RAF");
            System.out.println("0. Return to Main Menu");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();
                    String newYear = chooseYear();
                    userStudent.updateInfo(newName, newYear);
                    break;
                case "2": 
                    userStudent.viewDetails(); 
                    break;
                case "3": 
                    ChangeCourse(); 
                    break;
                case "4": 
                    userStudent.printRAF(); 
                    break;
                case "0": 
                    return;
                default: 
                    System.out.println("Invalid choice.");
            }
        }
    }

    static String chooseYear() {
        while (true) {
            System.out.print("Select Year (1-4): ");
            String input = sc.nextLine();
            switch (input) {
                case "1": 
                    return "1st Year";
                case "2": 
                    return "2nd Year";
                case "3": 
                    return "3rd Year";
                case "4": 
                    return "4th Year";
                default: 
                    System.out.println("Invalid choice. Please select 1-4.");
            }
        }
    }

    static void browseCourses() {
        System.out.println("\n--- AVAILABLE COURSES ---");
        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i + 1) + ". " + courses.get(i).name);
        }
    }

    static void ChangeCourse() {
        if (userStudent.enrolledCourse != null) {
            System.out.println("Currently enrolled in: " + userStudent.enrolledCourse.name);
            System.out.print("Do you want to change the course? (y/n): ");
            String input = sc.nextLine();
            if (!input.equalsIgnoreCase("y")) {
                System.out.println("No changes made.");
                return;
            }
        }

        browseCourses();
        System.out.print("Select course number to enroll: ");
        try {
            int choice = Integer.parseInt(sc.nextLine());
            if (choice < 1 || choice > courses.size()) {
                System.out.println("Invalid course selection.");
                return;
            }
            userStudent.enrolledCourse = courses.get(choice - 1);
            System.out.println("Enrolled in " + userStudent.enrolledCourse.name + " successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
        studentManagementMenu();
    }
}