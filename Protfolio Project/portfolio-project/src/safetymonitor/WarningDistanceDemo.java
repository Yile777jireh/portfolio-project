package safetymonitor;

/**
 * Compares warning distances using a recorded parking sensor session.
 *
 * @author Yile Yang
 */
public final class WarningDistanceDemo {

    private WarningDistanceDemo() {
    }

    public static void main(String[] args) {
        SafetyMonitor monitor = new SafetyMonitor1();

        // Distance from the rear bumper to a wall while parking.
        monitor.record(0, 200);
        monitor.record(2, 140);
        monitor.record(4, 100);
        monitor.record(7, 70);

        int[] warningDistances = {80, 100, 150};

        System.out.println("Limit (cm) | Time within range at the end (s)");
        for (int limit : warningDistances) {
            monitor.setWarningDistance(limit);
            System.out.printf("%10d | %d%n", limit, monitor.secondsNearby());
        }
    }
}