public class CpuUsageStats {

    public static void main(String[] args) {

        double[] cpuUsage = {65.5,70.5,85.5,55.5};

        double highest = cpuUsage[0];
        double lowest = cpuUsage[0];
        double sum = 0;

        for (double usage : cpuUsage) {
            if (usage > highest) {
                highest = usage;
            }
            if (usage < lowest) {
                lowest = usage;
            }
            sum += usage;
        }

        double average = sum / cpuUsage.length;

        System.out.println("Highest CPU Load: " + highest + "%");
        System.out.println("Lowest CPU Load: " + lowest + "%");
        System.out.println("Average CPU Load: " + average + "%");
    }
}
