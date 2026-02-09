public class LoginAttempts {
    public static void main(String[] args) {
        String[] users = {"Alice", "Bob", "Charlie", "David"};
        int[] attempts = {1, 4, 2, 5};

        for (int i = 0; i < users.length; i++)
            if (attempts[i] > 3)
                System.out.println("ALERT: " + users[i] + " has more than 3 failed attempts!");
    }
}
