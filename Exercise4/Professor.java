public class Professor {
    private String name;
    private String department;
    
    public Professor(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public void assignGrade(Student student, String courseName, int credits, double grade) {
        if (student == null) {
            System.out.println("Error: Student cannot be null");
            return;
        }

        if (grade < 0.0 || grade > 4.0) {
            System.out.println("Error: Grade must be between 0.0 and 4.0");
            return;
        }

        if (credits <= 0) {
            System.out.println("Error: Credits must be positive");
            return;
        }
        
        System.out.println("\nProfessor " + name + " is assigning a grade...");

        if (student.hasTakenCourse(courseName)) {
            System.out.println("Student already has " + courseName + ". Updating grade...");
            student.updateCourseGrade(courseName, grade);
        } else {
            CourseRecord record = new CourseRecord(courseName, credits, grade);
            student.addCourseRecord(record);
        }
        
        System.out.println("Grade assigned successfully!");
    }

    public void assignMultipleGrades(Student student, CourseRecord[] courses) {
        if (student == null || courses == null) {
            System.out.println("Error: Invalid input");
            return;
        }
        
        System.out.println("\nProfessor " + name + " is assigning multiple grades...");
        for (CourseRecord course : courses) {
            assignGrade(student, course.getCourseName(), course.getCredits(), course.getGrade());
        }
    }
    
    public String getName() {
        return name;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void displayInfo() {
        System.out.println("Professor: " + name + " | Department: " + department);
    }
}
