// to calculate percentage of six subjects
public class Percentage {
    public static void main(String[] args) {
        int subject1 = 85;
        int subject2 = 92;
        int subject3 = 78;
        int subject4 = 96;
        int subject5 = 88;
        int subject6 = 91;

        int totalMarks = subject1 + subject2 + subject3 + subject4 + subject5 + subject6;
        double percentage = (double) totalMarks / 600 * 100;

        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage: " + percentage + "%");
    }
}
