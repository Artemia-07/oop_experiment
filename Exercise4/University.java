import java.util.ArrayList;
import java.util.List;
public class University {
    private String name;
    private List<Student> students;
    private List<Professor> professors;
    
    public University(String name) {
        this.name = name;
        this.students = new ArrayList<>();
        this.professors = new ArrayList<>();
    }
    
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Added student: " + student.getName() + " (ID: " + student.getStudentId() + ")");
    }
    
    public void addProfessor(Professor professor) {
        professors.add(professor);
        System.out.println("Added professor: " + professor.getName());
    }
    
    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getStudentId() == id) {
                return student;
            }
        }
        return null;
    }
    
    public Student findStudentByName(String name) {
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                return student;
            }
        }
        return null;
    }
    
    public Professor findProfessorByName(String name) {
        for (Professor professor : professors) {
            if (professor.getName().equalsIgnoreCase(name)) {
                return professor;
            }
        }
        return null;
    }
    
    public void displayAllStudents() {
        System.out.println("\n=== All Students in " + name + " ===");
        if (students.isEmpty()) {
            System.out.println("No students enrolled yet.");
        } else {
            for (Student student : students) {
                System.out.println("- " + student.getName() + " (ID: " + student.getStudentId() + 
                                 ", GPA: " + String.format("%.2f", student.calculateGPA()) + ")");
            }
        }
    }
    
    public void displayAllProfessors() {
        System.out.println("\n=== All Professors in " + name + " ===");
        if (professors.isEmpty()) {
            System.out.println("No professors hired yet.");
        } else {
            for (Professor professor : professors) {
                System.out.println("- " + professor.getName() + " (" + professor.getDepartment() + ")");
            }
        }
    }
}
