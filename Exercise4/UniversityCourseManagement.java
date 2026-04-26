import java.util.List;
public class UniversityCourseManagement {
    public static void main(String[] args) {
        System.out.println("=== UNIVERSITY COURSE MANAGEMENT SYSTEM ===\n");

        University university = new University("State University");

        Professor profSmith = new Professor("Dr. Smith", "Computer Science");
        Professor profJohnson = new Professor("Dr. Johnson", "Mathematics");
        
        university.addProfessor(profSmith);
        university.addProfessor(profJohnson);

        Student student1 = new Student(1001, "Alice Johnson");
        Student student2 = new Student(1002, "Bob Williams");
        Student student3 = new Student(1003, "Carol Davis");
        
        university.addStudent(student1);
        university.addStudent(student2);
        university.addStudent(student3);

        System.out.println("\n--- Initial Student Information ---");
        student1.displayInfo();

        System.out.println("\n=== GRADE ASSIGNMENT ===");

        profSmith.assignGrade(student1, "Introduction to Programming", 3, 3.7);
        profSmith.assignGrade(student1, "Data Structures", 4, 3.5);
        profSmith.assignGrade(student1, "Algorithms", 3, 3.9);

        profJohnson.assignGrade(student2, "Calculus I", 4, 3.2);
        profJohnson.assignGrade(student2, "Linear Algebra", 3, 2.8);

        profSmith.assignGrade(student3, "Web Development", 3, 4.0);

        System.out.println("\n=== UPDATING GRADES ===");
        profSmith.assignGrade(student1, "Data Structures", 4, 3.8); // Update existing course

        System.out.println("\n=== STUDENT INFORMATION AFTER GRADING ===");
        student1.displayInfo();
        student2.displayInfo();
        student3.displayInfo();

        System.out.println("\n=== GPA CALCULATION DEMONSTRATION ===");
        System.out.println("Alice's GPA: " + String.format("%.3f", student1.calculateGPA()));
        System.out.println("Bob's GPA: " + String.format("%.3f", student2.calculateGPA()));
        System.out.println("Carol's GPA: " + String.format("%.3f", student3.calculateGPA()));

        System.out.println("\n=== ENCAPSULATION DEMONSTRATION ===");
        System.out.println("Attempting to directly modify student's course records...");

        List<CourseRecord> records = student1.getCourseRecords();
        System.out.println("Student's courses (read-only view):");
        for (CourseRecord record : records) {
            System.out.println("  - " + record);
        }

        System.out.println("\nAttempting to modify the returned list...");
        records.clear();
        System.out.println("After modifying copy, student still has " + student1.getNumberOfCourses() + " courses");

        System.out.println("\n=== GRADE VALIDATION ===");
        System.out.println("Attempting to assign invalid grade (5.0)...");
        profSmith.assignGrade(student1, "Invalid Course", 3, 5.0); // Should show error
        
        System.out.println("\nAttempting to assign invalid grade (-1.0)...");
        profSmith.assignGrade(student1, "Another Course", 3, -1.0); // Should show error

        System.out.println("\n=== GPA EDGE CASES ===");
        Student newStudent = new Student(1004, "Diana Prince");
        System.out.println("New student with no courses - GPA: " + newStudent.calculateGPA());

        System.out.println("\n=== BULK GRADE ASSIGNMENT ===");
        CourseRecord[] mathCourses = {
            new CourseRecord("Calculus II", 4, 3.5),
            new CourseRecord("Statistics", 3, 3.2),
            new CourseRecord("Discrete Mathematics", 3, 3.8)
        };
        profJohnson.assignMultipleGrades(student2, mathCourses);
        student2.displayInfo();

        System.out.println("\n=== UNIVERSITY SUMMARY ===");
        university.displayAllProfessors();
        university.displayAllStudents();

        System.out.println("\n=== DEAN'S LIST (GPA >= 3.5) ===");
        for (Student student : new Student[]{student1, student2, student3, newStudent}) {
            double gpa = student.calculateGPA();
            if (gpa >= 3.5) {
                System.out.println("✓ " + student.getName() + " (GPA: " + String.format("%.2f", gpa) + ")");
            }
        }

        System.out.println("\n=== POLYMORPHISM WITH EVALUATABLE ===");
        Evaluatable evaluatable = student1;
        System.out.println(student1.getName() + " as Evaluatable has GPA: " + 
                          String.format("%.2f", evaluatable.calculateGPA()));
    }
}
