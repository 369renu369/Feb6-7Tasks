public class DuplicateTransactions {
     public static void main(String[] args) {

        int[] tx = {101, 202, 303, 101, 404, 202};

        System.out.println("Duplicate Transaction IDs:");

        for (int i = 0; i < tx.length; i++) {
            for (int j = i + 1; j < tx.length; j++) {
                if (tx[i] == tx[j]) {
                    System.out.println(tx[i]);
                    break; 
                }
            }
        }
    }
}
