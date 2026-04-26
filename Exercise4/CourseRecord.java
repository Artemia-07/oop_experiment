public class CourseRecord {
    private String courseName;
    private int credits;
    private double grade; // 0.0 to 4.0
    
    public CourseRecord(String courseName, int credits, double grade) {
        this.courseName = courseName;
        this.credits = credits;
        setGrade(grade); // Using setter for validation
    }
    
    public String getCourseName() {
        return courseName;
    }
    
    public int getCredits() {
        return credits;
    }
    
    public double getGrade() {
        return grade;
    }
    
    public void setGrade(double grade) {
        if (grade < 0.0) {
            this.grade = 0.0;
        } else if (grade > 4.0) {
            this.grade = 4.0;
        } else {
            this.grade = grade;
        }
    }
    
    @Override
    public String toString() {
        return String.format("%s (Credits: %d, Grade: %.2f)", courseName, credits, grade);
    }
}
