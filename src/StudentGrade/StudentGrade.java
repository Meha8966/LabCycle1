public class StudentGrade {
    public static void main(String[] args) {
        int marks = 85;

        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade = A");
        } else if (marks >= 80) {
            System.out.println("Grade = B");
        } else if (marks >= 70) {
            System.out.println("Grade = C");
        } else {
            System.out.println("Grade = D");
        }
    }
}