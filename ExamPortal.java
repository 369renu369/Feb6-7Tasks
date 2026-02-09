public class ExamPortal {
    public static void main(String[] args) {

        int[] marks = {85, 45, 110, -5, 67, 30, 95};

        int passCount = 0;
        int failCount = 0;

        for (int i = 0; i < marks.length; i++) {

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks for student " + i + ": " + marks[i]);
                continue;
            }

            if (marks[i] >= 40) {
                passCount++;
            } else {
                failCount++;
            }
        }

        System.out.println("\nTotal Passed Students: " + passCount);
        System.out.println("Total Failed Students: " + failCount);
    }
}

