import java.util.ArrayList;
import java.util.List;

/**
 * Stores time and distance readings for one nearby object.
 */
public final class SafetyMonitor {

    private static final int DEFAULT_WARNING_CM = 100;

    private record Reading(int second, int distanceCm) { }

    private final List<Reading> readings = new ArrayList<>();
    private int warningCm = DEFAULT_WARNING_CM;

    /**
     * Adds a reading taken after the previous one.
     */
    public void record(int second, int distanceCm) {
        int n = size();
        if (second < 0 || distanceCm < 0 || (n > 0 && second <= timeAt(n - 1))) {
            throw new IllegalArgumentException(
                    "Use nonnegative values and increasing times.");
        }
        readings.add(new Reading(second, distanceCm));
    }

    public int size() {
        return readings.size();
    }

    public int timeAt(int i) {
        return readings.get(i).second();
    }

    public int distanceAt(int i) {
        return readings.get(i).distanceCm();
    }

    public void setWarningDistance(int cm) {
        if (cm <= 0) {
            throw new IllegalArgumentException("Warning distance must be positive.");
        }
        warningCm = cm;
    }

    public int warningDistance() {
        return warningCm;
    }

    public boolean isTooClose() {
        return size() > 0 && distanceAt(size() - 1) <= warningDistance();
    }

    /**
     * Checks the approach rate between the last two readings.
     */
    public boolean isApproachingFast(int cmPerSecond) {
        if (cmPerSecond <= 0) {
            throw new IllegalArgumentException("Approach rate must be positive.");
        }

        int last = size() - 1;
        if (last < 1) {
            return false;
        }

        long elapsed = timeAt(last) - timeAt(last - 1);
        int drop = distanceAt(last - 1) - distanceAt(last);
        return drop >= elapsed * cmPerSecond;
    }

    /**
     * Returns the time spanned by the latest consecutive readings
     * within the current warning distance.
     */
    public int secondsNearby() {
        if (!isTooClose()) {
            return 0;
        }

        int last = size() - 1;
        int first = last;
        while (first > 0 && distanceAt(first - 1) <= warningDistance()) {
            first--;
        }
        return timeAt(last) - timeAt(first);
    }

    /**
     * Follows one object as it approaches, stays nearby, and moves away.
     */
    public static void main(String[] args) {
        SafetyMonitor monitor = new SafetyMonitor();
        int[][] samples = {
                {0, 300},
                {2, 150},
                {3, 100},
                {6, 100},
                {7, 130}
        };

        System.out.println("second  cm  close  fast  nearby(s)");
        for (int[] sample : samples) {
            monitor.record(sample[0], sample[1]);
            System.out.printf("%6d %3d %6b %5b %10d%n",
                    sample[0], sample[1], monitor.isTooClose(),
                    monitor.isApproachingFast(75), monitor.secondsNearby());
        }

        monitor.setWarningDistance(150);
        System.out.printf("At a %d cm limit: close=%b, nearby=%d s%n",
                monitor.warningDistance(), monitor.isTooClose(),
                monitor.secondsNearby());
    }
}