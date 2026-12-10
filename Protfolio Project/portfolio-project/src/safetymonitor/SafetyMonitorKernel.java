package safetymonitor;

import components.standard.Standard;

/**
 * Kernel operations for a monitor that stores readings for one object.
 * Each reading contains a time in seconds and a distance in centimeters.
 * Readings are ordered from oldest to newest, starting at index 0.
 *
 * @initially there are no readings and the warning distance is 100 cm
 *
 * @author Yile Yang
 */
public interface SafetyMonitorKernel extends Standard<SafetyMonitor> {

    /**
     * Adds a reading to the end of the history.
     *
     * @param second
     *            the time of the reading in seconds
     * @param distanceCm
     *            the distance of the object in centimeters
     * @updates this
     * @requires second >= 0 and distanceCm >= 0, and if the history is
     *           nonempty, second is greater than the last recorded time
     * @ensures the history is the old history followed by the reading
     *          (second, distanceCm), and the warning distance is unchanged
     */
    void record(int second, int distanceCm);

    /**
     * Reports the number of readings.
     *
     * @return the number of readings in the history
     * @ensures size equals the length of the history
     */
    int size();

    /**
     * Reports the time of the reading at index i.
     *
     * @param i
     *            the zero-based index of the reading
     * @return the time in seconds
     * @requires 0 <= i and i < size()
     * @ensures timeAt equals the time of reading i
     */
    int timeAt(int i);

    /**
     * Reports the distance of the reading at index i.
     *
     * @param i
     *            the zero-based index of the reading
     * @return the distance in centimeters
     * @requires 0 <= i and i < size()
     * @ensures distanceAt equals the distance of reading i
     */
    int distanceAt(int i);

    /**
     * Changes the warning distance.
     *
     * @param cm
     *            the new warning distance in centimeters
     * @updates this
     * @requires cm > 0
     * @ensures the warning distance equals cm and the history is unchanged
     */
    void setWarningDistance(int cm);

    /**
     * Reports the current warning distance.
     *
     * @return the warning distance in centimeters
     * @ensures warningDistance equals the current warning distance
     */
    int warningDistance();
}