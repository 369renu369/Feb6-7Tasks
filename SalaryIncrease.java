public class SalaryIncrease {

    public static void main(String[] args) {

        double[] salaries = {30000, 45000, 55000, 60000};

        for (int i = 0; i < salaries.length; i++) {
            salaries[i] = salaries[i] + (salaries[i] * 0.10);
        }

        System.out.println("Updated Salaries:");
        for (double salary : salaries) {
            System.out.println(salary);
        }
    }
}
