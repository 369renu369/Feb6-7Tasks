public class EmplyID {
     public static void main(String[] args) {
       
        int[] employeeIDs = {101, 102, 103, 104, 105};

        System.out.println("Employee IDs:");
        for (int id : employeeIDs) {
            System.out.println(id);
        }

        System.out.println("Total number of employees: " + employeeIDs.length);
    }
}
