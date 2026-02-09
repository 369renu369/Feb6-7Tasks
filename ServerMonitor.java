public class ServerMonitor {
    public static void main(String[] args) {

        int[] status = {1, 0, 0, 1, 0, 0, 0, 1};

        int totalDown = 0;
        int currentDown = 0;
        int longestDown = 0;

        for (int i = 0; i < status.length; i++) {

            if (status[i] == 0) {
                totalDown++;
                currentDown++;
                if (currentDown > longestDown) {
                    longestDown = currentDown;
                }
            } else {
                currentDown = 0; 
            }
        }

        System.out.println("Total downtime hours: " + totalDown);
        System.out.println("Longest continuous downtime: " + longestDown);
    }
}
