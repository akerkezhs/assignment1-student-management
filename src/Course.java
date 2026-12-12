public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor name cannot be empty");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Array size must be positive");
        }
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add a null student.");
            return;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of bounds (0-"
                    + (students.length - 1) + ").");
            return;
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (best == null || students[i].getCredits() > best.getCredits()) {
                    best = students[i];
                }
            }
        }
        return best;
    }

    @Override
    public String toString() {
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                count++;
            }
        }
        return "Course{name='" + courseName + "', instructor='" + instructor
                + "', enrolled=" + count + "/" + students.length
                + ", averageGPA=" + String.format("%.2f", courseAverageGPA()) + "}";
    }
}
