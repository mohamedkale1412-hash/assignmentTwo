import java.util.Scanner;
public class Main {

    static final int NUM_STUDENTS = 5;
    static final int NUM_SUBJECTS = 3;
    static final String[] SUBJECTS = {"Anatomy", "Chemistry", "Biology"};

    static String[] names = new String[NUM_STUDENTS];
    static int[][] grades = new int[NUM_STUDENTS][NUM_SUBJECTS];

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inputStudentData();
        mainMenu();
        scanner.close();
    }

    // ---------- step 1: Input student names and grades ---------- عملت الجزء بتاع ال الدراجات با chatgpt
    static void inputStudentData() {
        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            names[i] = scanner.nextLine();

            for (int j = 0; j < NUM_SUBJECTS; j++) {
                int grade = readValidGrade(names[i], SUBJECTS[j]);
                grades[i][j] = grade;
            }
        }
    }

    static int readValidGrade(String studentName, String subjectName) {
        int grade;

        while (true) {
            System.out.print("Enter grade for " + studentName + " in " + subjectName + " : ");

            if (scanner.hasNextInt()) {
                grade = scanner.nextInt();
                scanner.nextLine();
                if (grade >= 0 && grade <= 100) {
                    return grade;
                }
            } else {
                scanner.next();
            }

            System.out.println("Invalid grade.");
        }
    }

    // ---------- STEP 2: Main Menu ----------
    static void mainMenu() {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Show All Students names.");
            System.out.println("2. Show all Students grades in each subject.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice;

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.next();
                System.out.println("Invalid option. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    showAllNames();
                    break;
                case 2:
                    showAllGrades();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    countPassedStudents();
                    break;
                case 0:
                    exit = true;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose again.");
            }
        }
    }

    // ---------- Option 1 ----------
    static void showAllNames() {
        System.out.println("\n-- Student Names --");
        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.println((i + 1) + ". " + names[i]);
        }
    }

    // ---------- Option 2 ---------- (بصراحه هنا استعمل ChatGpt)
    static void showAllGrades() {
        System.out.println("\n-- Student Grades --");


        System.out.printf("%-15s", "Name");
        for (int j = 0; j < NUM_SUBJECTS; j++) {
            System.out.printf("%-11s", SUBJECTS[j]);
        }
        System.out.println("Average   Letter");

        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.printf("%-15s", names[i]);
            int sum = 0;
            for (int j = 0; j < NUM_SUBJECTS; j++) {
                System.out.printf("%-11d", grades[i][j]);
                sum += grades[i][j];
            }
            double avg = (double) sum / NUM_SUBJECTS;
            System.out.printf("%-10.2f%s%n", avg, letterGrade(avg));
        }

        System.out.println("\n-- Subject Statistics --");
        for (int j = 0; j < NUM_SUBJECTS; j++) {
            int sum = 0;
            int highest = Integer.MIN_VALUE;
            String topStudent = "";

            for (int i = 0; i < NUM_STUDENTS; i++) {
                sum += grades[i][j];
                if (grades[i][j] > highest) {
                    highest = grades[i][j];
                    topStudent = names[i];
                }
            }

            double subjectAvg = (double) sum / NUM_STUDENTS;
            System.out.printf("%s -> Average: %.2f, Highest: %d (%s)%n",
                    SUBJECTS[j], subjectAvg, highest, topStudent);
        }
    }

    // ---------- Option 3 ---------- و هنا كمان استعملته في كام حاجه
    static void searchStudent() {
        System.out.print("\nEnter student name to search: ");
        String query = scanner.nextLine().trim();

        boolean found = false;
        for (int i = 0; i < NUM_STUDENTS; i++) {
            if (names[i].equalsIgnoreCase(query)) {
                found = true;
                System.out.println("\nStudent found: " + names[i]);
                int sum = 0;
                for (int j = 0; j < NUM_SUBJECTS; j++) {
                    System.out.println("  " + SUBJECTS[j] + ": " + grades[i][j]);
                    sum += grades[i][j];
                }
                double avg = (double) sum / NUM_SUBJECTS;
                System.out.printf("  Average: %.2f%n", avg);
                System.out.println("  Letter Grade: " + letterGrade(avg));
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // ---------- Option 4 ----------
    static void countPassedStudents() {
        int passedCount = 0;

        for (int i = 0; i < NUM_STUDENTS; i++) {
            int sum = 0;
            for (int j = 0; j < NUM_SUBJECTS; j++) {
                sum += grades[i][j];
            }
            double avg = (double) sum / NUM_SUBJECTS;
            if (avg >= 50) {
                passedCount++;
            }
        }

        System.out.println("\nNumber of passed students (average >= 50): " + passedCount);
    }

    static String letterGrade(double grade) {
        if (grade >= 85) return "A";
        else if (grade >= 75) return "B";
        else if (grade >= 65) return "C";
        else if (grade >= 50) return "D";
        else return "F";
    }
}
