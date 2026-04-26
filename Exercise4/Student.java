import java.util.ArrayList;
import java.util.List;
public class Student implements Evaluatable {
    private int studentId;
    private String name;
    private List<CourseRecord> courseRecords;
    
    public Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.courseRecords = new ArrayList<>();
    }

    public void addCourseRecord(CourseRecord record) {
        if (record != null) {
            courseRecords.add(record);
            System.out.println("Added course record: " + record.getCourseName() + 
                             " for student " + name + " (ID: " + studentId + ")");
        }
    }

    public boolean updateCourseGrade(String courseName, double newGrade) {
        for (CourseRecord record : courseRecords) {
            if (record.getCourseName().equalsIgnoreCase(courseName)) {
                record.setGrade(newGrade);
                System.out.println("Updated grade for " + courseName + " to " + newGrade);
                return true;
            }
        }
        System.out.println("Course " + courseName + " not found for student " + name);
        return false;
    }

    public List<CourseRecord> getCourseRecords() {
        return new ArrayList<>(courseRecords); 
    }

    public int getNumberOfCourses() {
        return courseRecords.size();
    }

    public boolean hasTakenCourse(String courseName) {
        for (CourseRecord record : courseRecords) {
            if (record.getCourseName().equalsIgnoreCase(courseName)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public double calculateGPA() {
        if (courseRecords.isEmpty()) {
            return 0.0;
        }
        
        double totalGradePoints = 0;
        int totalCredits = 0;
        
        for (CourseRecord record : courseRecords) {
            totalGradePoints += record.getGrade() * record.getCredits();
            totalCredits += record.getCredits();
        }
        
        if (totalCredits == 0) {
            return 0.0;
        }
        
        return totalGradePoints / totalCredits;
    }

    public int getStudentId() {
        return studentId;
    }
    
    public String getName() {
        return name;
    }

    public void displayInfo() {
        System.out.println("\n=== Student Information ===");
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Number of Courses: " + courseRecords.size());
        System.out.println("GPA: " + String.format("%.2f", calculateGPA()));
        
        if (!courseRecords.isEmpty()) {
            System.out.println("\nCourse Records:");
            for (CourseRecord record : courseRecords) {
                System.out.println("  • " + record);
            }
        }
    }
}
