public class SecuritySystem {

    public static void main(String[] args) {
        
        int[] failedAttempts = {1, 4, 2, 5, 0};

        for (int i = 0; i < failedAttempts.length; i++) {
            if (failedAttempts[i] > 3) {
                System.out.println("ALERT: User " + i +
                        " has exceeded failed login attempts (" +
                        failedAttempts[i] + ")");
            }
        }
    }
}
