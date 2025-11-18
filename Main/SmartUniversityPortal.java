package Main;

import java.util.Scanner;
import java.time.LocalDateTime;

import Managers.*;
import Models.*;

public class SmartUniversityPortal {

    private Scanner scanner = new Scanner(System.in);

    // Managers
    private PersonManager pm = new PersonManager();
    private CourseManager cm = new CourseManager();
    private EnrollmentManager em = new EnrollmentManager(cm, pm);
    private GradeManager gm = new GradeManager(pm, cm);
    private DepartmentManager dm = new DepartmentManager();
    private Library library = new Library("TechVerse Central Library");
    private LibraryManager lm = new LibraryManager(library);
    private FinancialManager fm = new FinancialManager(pm, cm);
    private FacilityManager fac = new FacilityManager();

    // --------------------------------------------------------------
    // Constructor → loads sample data from your original main
    // --------------------------------------------------------------
    public SmartUniversityPortal() {

        // Students
        UndergraduateStudent u1 = new UndergraduateStudent(
                "S1001", "Ali Khan", "ali@uni.edu", "0300-1111111", "BSCS", 2);

        GraduateStudent g1 = new GraduateStudent(
                "S1002", "Sara Ali", "sara@uni.edu", "0300-2222222", "MSCS", "F101");

        PhDStudent p1 = new PhDStudent(
                "S1003", "Zain Malik", "zain@uni.edu", "0300-3333333", "PhD-CS", "Machine Learning");

        pm.addPerson(u1);
        pm.addPerson(g1);
        pm.addPerson(p1);

        // Faculty
        Professor prof = new Professor(
                "F500", "Dr. Ahmed", "ahmed@uni.edu", "0333-4444444", "CS", 150000);

        Lecturer lec = new Lecturer(
                "F501", "Ms. Naila", "naila@uni.edu", "0333-5555555", "SE", 80000);

        pm.addPerson(prof);
        pm.addPerson(lec);

        // Staff
        Administrator admin = new Administrator(
                "ST01", "Mr. Khan", "khan@uni.edu", "0344-6667777", "Registrar", 60000);

        Librarian lib = new Librarian(
                "ST02", "Mrs. Fatima", "fatima@uni.edu", "0345-8889990", "Library", 50000);

        pm.addPerson(admin);
        pm.addPerson(lib);

        // Courses
        cm.createCourse("CS101", "Intro to Programming", 3, 40);
        cm.createCourse("CS201", "Data Structures", 3, 30);

        // Library Books
        library.addBook(new Book("B001", "Clean Code", "Robert Martin", 5));
        library.addBook(new Book("B002", "Artificial Intelligence", "Stuart Russell", 3));
        library.addBook(new Book("B003", "Data Structures in Java", "Goodrich", 2));

        // Facilities
        fac.addClassroom(new Classroom("R101", 60, "Main Building - Floor 1"));
        fac.addLab(new Lab("L201", 30, "VR & AI Lab"));
        fac.addOffice(new Office("O301", "Admin Block", 12));

        // Finance sample setting
        fm.setPerCreditRate("BSCS", 300.0);
    }

    // --------------------------------------------------------------
    // MAIN
    // --------------------------------------------------------------
    public static void main(String[] args) {
        SmartUniversityPortal portal = new SmartUniversityPortal();
        portal.start();
    }

    // --------------------------------------------------------------
    // MAIN MENU
    // --------------------------------------------------------------
    public void start() {
        while (true) {
            System.out.println("\n========== SMART UNIVERSITY PORTAL ==========");
             System.out.println("Developed by: Sahil Bhatti");
            System.out.println("1. Admin Dashboard");
            System.out.println("2. Faculty Dashboard");
            System.out.println("3. Student Dashboard");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            int ch = readInt();

            switch (ch) {
                case 1: adminDashboard(); break;
                case 2: facultyDashboard(); break;
                case 3: studentDashboard(); break;
                case 4: return;
                default: System.out.println("Invalid option!");
            }
        }
    }

    // --------------------------------------------------------------
    // ADMIN DASHBOARD
    // --------------------------------------------------------------
    private void adminDashboard() {

        while (true) {
            System.out.println("\n===== ADMIN DASHBOARD =====");
            System.out.println("1. People Manager");
            System.out.println("2. Courses");
            System.out.println("3. Enrollment");
            System.out.println("4. Departments");
            System.out.println("6. Library");
            System.out.println("7. Finance");
            System.out.println("8. Facilities");
            System.out.println("8. Back");

            int ch = readInt();

            switch (ch) {
                case 1: pm.printAll(); break;
                case 2: adminCourses(); break;
                case 3: adminEnroll(); break;
                case 4: adminDepartments(); break;
                case 5: adminLibrary(); break;
                case 6: adminFinance(); break;
                case 7: adminFacilities(); break;
                case 8: return;
                default: System.out.println("Invalid.");
            }
        }
    }

    // --------------------------------------------------------------
    // ADMIN → COURSES
    // --------------------------------------------------------------
    private void adminCourses() {
        while (true) {
            System.out.println("\n--- COURSE MANAGER ---");
            System.out.println("1. List All Courses");
            System.out.println("2. Create Course");
            System.out.println("3. Back");

            int ch = readInt();

            if (ch == 1) cm.listCourses();
            else if (ch == 2) {
                System.out.print("Code: ");
                String code = scanner.nextLine();
                System.out.print("Title: ");
                String title = scanner.nextLine();
                System.out.print("Credits: ");
                int cr = readInt();
                System.out.print("Capacity: ");
                int cap = readInt();
                cm.createCourse(code, title, cr, cap);
            }
            else if (ch == 3) return;
            else System.out.println("Invalid.");
        }
    }

    // --------------------------------------------------------------
    // ADMIN → ENROLLMENT
    // --------------------------------------------------------------
    private void adminEnroll() {
        System.out.println("\n--- ENROLL STUDENT ---");
        System.out.print("Student ID: ");
        String sid = scanner.nextLine();
        System.out.print("Course Code: ");
        String cid = scanner.nextLine();

        em.enrollStudent(sid, cid);
    }

    // --------------------------------------------------------------
    // ADMIN → GRADES
    // --------------------------------------------------------------
    private void adminGrades() {
        System.out.println("\n--- ASSIGN GRADE ---");
        System.out.print("Student ID: ");
        String sid = scanner.nextLine();
        System.out.print("Course Code: ");
        String cid = scanner.nextLine();
        System.out.print("Grade: ");
        String grade = scanner.nextLine();

        gm.assignGrade(sid, cid, grade);
    }

    // --------------------------------------------------------------
    // ADMIN → DEPARTMENTS
    // --------------------------------------------------------------
    private void adminDepartments() {
        while (true) {
            System.out.println("\n--- DEPARTMENTS ---");
            System.out.println("1. Create Department");
            System.out.println("2. View All Departments");
            System.out.println("3. Back");

            int ch = readInt();

            if (ch == 1) {
                System.out.print("Code: ");
                String code = scanner.nextLine();
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Budget: ");
                double b = readDouble();
                dm.createDepartment(code, name, b);
            }
            else if (ch == 2) dm.printAllDepartments();
            else if (ch == 3) return;
            else System.out.println("Invalid.");
        }
    }

    // --------------------------------------------------------------
    // ADMIN → LIBRARY
    // --------------------------------------------------------------
    private void adminLibrary() {
        while (true) {
            System.out.println("\n--- LIBRARY ---");
            System.out.println("1. List Available Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. List Borrow Records");
            System.out.println("5. Back");

            int ch = readInt();

            if (ch == 1) lm.listAvailableBooks();
            else if (ch == 2) {
                System.out.print("Person ID: ");
                String id = scanner.nextLine();
                System.out.print("Role: ");
                String role = scanner.nextLine();
                System.out.print("ISBN: ");
                String isbn = scanner.nextLine();
                lm.borrowBook(id, role, isbn);
            }
            else if (ch == 3) {
                System.out.print("Person ID: ");
                String id = scanner.nextLine();
                System.out.print("ISBN: ");
                String isbn = scanner.nextLine();
                lm.returnBook(id, isbn);
            }
            else if (ch == 4) lm.listBorrowRecords();
            else if (ch == 5) return;
            else System.out.println("Invalid.");
        }
    }

    // --------------------------------------------------------------
    // ADMIN → FINANCE
    // --------------------------------------------------------------
    private void adminFinance() {
        while (true) {
            System.out.println("\n--- FINANCE ---");
            System.out.println("1. Generate Invoice");
            System.out.println("2. Process Payment");
            System.out.println("3. Award Scholarship");
            System.out.println("4. Salary Payment");
            System.out.println("5. Back");

            int ch = readInt();

            if (ch == 1) {
                System.out.print("Student ID: ");
                String sid = scanner.nextLine();

                Student s = pm.findStudentById(sid);
                if (s != null) {
                    Invoice inv = fm.generateInvoiceForStudent(s);
                    System.out.println("Invoice Amount: " + inv.getAmount());
                } else {
                    System.out.println("Invalid Student ID");
                }
            }
            else if (ch == 2) {
                System.out.print("Student ID: ");
                String sid = scanner.nextLine();
                System.out.print("Amount: ");
                double amt = readDouble();
                fm.processPayment(sid, amt, "Manual Payment");
            }
            else if (ch == 3) {
                System.out.print("Scholarship ID: ");
                String id = scanner.nextLine();
                System.out.print("Amount: ");
                double amt = readDouble();
                System.out.print("Student ID: ");
                String sid = scanner.nextLine();

                Scholarship sch = new Scholarship(id, Scholarship.Type.MERIT, amt, sid);
                fm.awardScholarship(sch);
            }
            else if (ch == 4) {
                System.out.print("Faculty ID: ");
                String fid = scanner.nextLine();

                Faculty f = pm.findFacultyById(fid);
                if (f != null) {
                    System.out.print("Salary Amount: ");
                    double amt = readDouble();
                    fm.processSalaryPayment(f, amt);
                } else {
                    System.out.println("Invalid Faculty ID");
                }
            }
            else if (ch == 5) return;
            else System.out.println("Invalid.");
        }
    }

    // --------------------------------------------------------------
    // ADMIN → FACILITIES
    // --------------------------------------------------------------
    private void adminFacilities() {
        while (true) {
            System.out.println("\n--- FACILITIES ---");
            System.out.println("1. List Classrooms");
            System.out.println("2. List Labs");
            System.out.println("3. List Offices");
            System.out.println("4. Assign Office");
            System.out.println("5. Assign Lab to Course");
            System.out.println("6. Allocate Classroom");
            System.out.println("7. View Allocations");
            System.out.println("8. Back");

            int ch = readInt();

            if (ch == 1) fac.listClassrooms();
            else if (ch == 2) fac.listLabs();
            else if (ch == 3) fac.listOffices();
            else if (ch == 4) {
                System.out.print("Faculty ID: ");
                String fid = scanner.nextLine();
                System.out.print("Office ID: ");
                String oid = scanner.nextLine();
                fac.assignOfficeToFaculty(fid, oid);
            }
            else if (ch == 5) {
                System.out.print("Course Code: ");
                String cid = scanner.nextLine();
                System.out.print("Lab ID: ");
                String lid = scanner.nextLine();
                fac.assignLabToCourse(cid, lid);
            }
            else if (ch == 6) {
                System.out.print("Room ID: ");
                String rid = scanner.nextLine();
                System.out.print("Course Code: ");
                String cid = scanner.nextLine();

                System.out.print("Start (YYYY-MM-DD HH:MM): ");
                LocalDateTime start = LocalDateTime.parse(scanner.nextLine().replace(" ", "T"));
                System.out.print("End (YYYY-MM-DD HH:MM): ");
                LocalDateTime end = LocalDateTime.parse(scanner.nextLine().replace(" ", "T"));

                fac.allocateClassroom(rid, cid, start, end);
            }
            else if (ch == 7) fac.printAllocations();
            else if (ch == 8) return;
            else System.out.println("Invalid.");
        }
    }

    // --------------------------------------------------------------
    // FACULTY DASHBOARD
    // --------------------------------------------------------------
    private void facultyDashboard() {

        System.out.print("Enter Faculty ID: ");
        String fid = scanner.nextLine();

        Faculty f = pm.findFacultyById(fid);
        if (f == null) {
            System.out.println("Invalid Faculty ID");
            return;
        }

        while (true) {
            System.out.println("\n===== FACULTY DASHBOARD =====");
            System.out.println("1. Upload Grades");
            System.out.println("2. Library Options");
            System.out.println("3. Back");

            int ch = readInt();

            if (ch == 1) {
                System.out.println("\n--- UPLOAD GRADE ---");
                System.out.print("Student ID: ");
                String sid = scanner.nextLine();
                System.out.print("Course Code: ");
                String cid = scanner.nextLine();
                System.out.print("Grade: ");
                String grade = scanner.nextLine();

                gm.assignGrade(sid, cid, grade);
            }
            else if (ch == 2) adminLibrary();
            else if (ch == 3) return;
            else System.out.println("Invalid.");
        }
    }

    // --------------------------------------------------------------
    // STUDENT DASHBOARD
    // --------------------------------------------------------------
    private void studentDashboard() {

        System.out.print("Enter Student ID: ");
        String sid = scanner.nextLine();

        Student s = pm.findStudentById(sid);
        if (s == null) {
            System.out.println("Invalid Student ID");
            return;
        }

        while (true) {
            System.out.println("\n===== STUDENT DASHBOARD =====");
            System.out.println("1. Enroll in Course");
            System.out.println("2. View Transcript");
            System.out.println("3. View GPA");
            System.out.println("4. Library Options");
            System.out.println("5. Financial Summary");
            System.out.println("6. Back");

            int ch = readInt();

            if (ch == 1) {
                System.out.print("Course Code: ");
                String cid = scanner.nextLine();
                em.enrollStudent(sid, cid);
            }
            else if (ch == 2) s.printTranscript();
            else if (ch == 3) System.out.println("GPA: " + s.calculateGPA());
            else if (ch == 4) adminLibrary();
            else if (ch == 5) fm.printFinancialSummaryForStudent(sid);
            else if (ch == 6) return;
            else System.out.println("Invalid.");
        }
    }

    // --------------------------------------------------------------
    // HELPERS
    // --------------------------------------------------------------
    private int readInt() {
        while (true) {
            try { return Integer.parseInt(scanner.nextLine()); }
            catch (Exception e) { System.out.print("Enter valid number: "); }
        }
    }

    private double readDouble() {
        while (true) {
            try { return Double.parseDouble(scanner.nextLine()); }
            catch (Exception e) { System.out.print("Enter valid number: "); }
        }
    }
}
