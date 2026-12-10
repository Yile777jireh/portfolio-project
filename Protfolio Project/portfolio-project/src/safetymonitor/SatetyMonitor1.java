package safetymonitor;

import java.util.ArrayList;

/**
 * ArrayList implementation of SafetyMonitor.
 *
 * @convention readings is not null and contains no null entries.
 *             Each time and distance is nonnegative. Times increase
 *             strictly from one entry to the next, and warningCm is positive.
 * @correspondence this monitor's history is the sequence of time and
 *                 distance pairs in readings, in list order. Its warning
 *                 distance in centimeters is warningCm.
 *
 * @author Yile Yang
 */
public final class SafetyMonitor1 extends SafetyMonitorSecondary {

    private static final int DEFAULT_WARNING_CM = 100;

    /**
     * One observation of the object.
     */
    private static final class Reading {

        private final int second;
        private final int distanceCm;

        private Reading(int second, int distanceCm) {
            this.second = second;
            this.distanceCm = distanceCm;
        }
    }

    private ArrayList<Reading> readings;
    private int warningCm;

    /**
     * Creates the initial representation.
     */
    private void createNewRep() {
        this.readings = new ArrayList<>();
        this.warningCm = DEFAULT_WARNING_CM;
    }

    /**
     * Creates an empty monitor with a warning distance of 100 cm.
     */
    public SafetyMonitor1() {
        this.createNewRep();
    }

    @Override
    public SafetyMonitor1 newInstance() {
        return new SafetyMonitor1();
    }

    @Override
    public void clear() {
        this.createNewRep();
    }

    @Override
    public void transferFrom(SafetyMonitor source) {
        assert source instanceof SafetyMonitor1 : "Wrong source type";
        assert source != this : "Source must be a different monitor";

        SafetyMonitor1 other = (SafetyMonitor1) source;
        this.readings = other.readings;
        this.warningCm = other.warningCm;
        other.createNewRep();
    }

    @Override
    public void record(int second, int distanceCm) {
        assert second >= 0 : "Time must be nonnegative";
        assert distanceCm >= 0 : "Distance must be nonnegative";

        int count = this.readings.size();
        assert count == 0 || second > this.readings.get(count - 1).second
                : "Time must be later than the previous reading";

        this.readings.add(new Reading(second, distanceCm));
    }

    @Override
    public int size() {
        return this.readings.size();
    }

    @Override
    public int timeAt(int i) {
        assert i >= 0 && i < this.readings.size() : "Invalid reading index";
        return this.readings.get(i).second;
    }

    @Override
    public int distanceAt(int i) {
        assert i >= 0 && i < this.readings.size() : "Invalid reading index";
        return this.readings.get(i).distanceCm;
    }

    @Override
    public void setWarningDistance(int cm) {
        assert cm > 0 : "Warning distance must be positive";
        this.warningCm = cm;
    }

    @Override
    public int warningDistance() {
        return this.warningCm;
    }
}