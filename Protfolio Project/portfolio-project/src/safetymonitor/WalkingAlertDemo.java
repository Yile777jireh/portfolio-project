package safetymonitor;

/**
 * Demonstrates live alerts for a person walking with a Safety Bubble device.
 *
 * @author Yile Yang
 */
public final class WalkingAlertDemo {

    private WalkingAlertDemo() {
    }

    public static void main(String[] args) {
        SafetyMonitor monitor = new SafetyMonitor1();
        int fastApproachRate = 75;
        int[][] readings = {
            {0, 300},
            {2, 150},
            {3, 100},
            {6, 100},
            {7, 180}
        };

        for (int[] reading : readings) {
            int second = reading[0];
            int distance = reading[1];
            monitor.record(second, distance);

            System.out.printf("%d s, %d cm: ", second, distance);
            if (monitor.isTooClose()) {
                System.out.println("Inside warning distance.");
            } else if (monitor.isApproachingFast(fastApproachRate)) {
                System.out.println("Object approaching quickly.");
            } else {
                System.out.println("No warning.");
            }
        }
    }
}