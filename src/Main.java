public class Main {

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aigerim Nurlanova", "S001", "Computer Science");
        Student s2 = new Student("Dias Kenzhebekov", "S002", "Software Engineering");
        Student s3 = new Student("Madina Saparova", "S003", "Data Analytics");
        Student s4 = new Student("Alan Bekov", "S004", "Computer Science");
        Student s5 = new Student("Akerke Zhaksylyk", "S005", "Big Data Analysis");



s1.updateGPA(3.8);
        s1.addCredits(60);
        s2.updateGPA(3.2);
        s2.addCredits(45);
        s3.updateGPA(3.6);
        s3.addCredits(72);
        s4.updateGPA(2.9);
        s4.addCredits(30);
        s5.updateGPA(3.9);
        s5.addCredits(66);

        System.out.println("=== Students ===");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        Course course = new Course("Object-Oriented Programming", "Dr. Smith", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);

        System.out.println("\n=== Error handling demo ===");
        course.addStudent(s1, 10);
        course.addStudent(null, 0);
        try {
            s1.updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n=== Course ===");
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());

        Student[] allStudents = {s1, s2, s3, s4, s5};

        System.out.println("\n=== Array processing ===");
        System.out.println("Top student (highest GPA): " + getTopStudent(allStudents));
        System.out.println("Number of honors students: " + countHonors(allStudents));
        System.out.println("Total credits earned: " + totalCredits(allStudents));
    }
}
