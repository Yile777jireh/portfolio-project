package safetymonitor;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests the secondary methods using SafetyMonitor1.
 *
 * @author Yile Yang
 */
public class SafetyMonitorSecondaryTest {

    @Test
    public void emptyMonitorReportsNoWarnings() {
        SafetyMonitor monitor = new SafetyMonitor1();

        assertFalse(monitor.isTooClose());
        assertFalse(monitor.isApproachingFast(75));
        assertEquals(0, monitor.secondsNearby());
        assertEquals(0, monitor.size());
    }

    @Test
    public void readingAtWarningDistanceCountsAsClose() {
        SafetyMonitor monitor = new SafetyMonitor1();
        monitor.record(2, 100);

        assertTrue(monitor.isTooClose());
        assertFalse(monitor.isApproachingFast(75));
        assertEquals(0, monitor.secondsNearby());

        monitor.record(3, 101);
        assertFalse(monitor.isTooClose());
    }

    @Test
    public void approachRateUsesElapsedSeconds() {
        SafetyMonitor monitor = new SafetyMonitor1();
        monitor.record(0, 300);
        monitor.record(2, 150);

        assertTrue(monitor.isApproachingFast(75));
        assertFalse(monitor.isApproachingFast(76));
        assertFalse(monitor.isTooClose());
    }

    @Test
    public void approachRateUsesOnlyTheLastTwoReadings() {
        SafetyMonitor monitor = new SafetyMonitor1();
        monitor.record(0, 300);
        monitor.record(1, 100);
        assertTrue(monitor.isApproachingFast(75));

        monitor.record(3, 100);
        assertFalse(monitor.isApproachingFast(1));

        monitor.record(4, 160);
        assertFalse(monitor.isApproachingFast(1));
    }

    @Test
    public void nearbyTimeRestartsAfterObjectLeavesRange() {
        SafetyMonitor monitor = new SafetyMonitor1();
        monitor.record(1, 90);
        monitor.record(4, 80);
        assertEquals(3, monitor.secondsNearby());

        monitor.record(5, 130);
        assertEquals(0, monitor.secondsNearby());

        monitor.record(7, 100);
        assertEquals(0, monitor.secondsNearby());

        monitor.record(12, 70);
        assertEquals(5, monitor.secondsNearby());
    }

    @Test
    public void changingLimitReevaluatesExistingReadings() {
        SafetyMonitor monitor = new SafetyMonitor1();
        monitor.record(2, 150);
        monitor.record(4, 100);
        monitor.record(7, 130);
        assertFalse(monitor.isTooClose());
        assertEquals(0, monitor.secondsNearby());

        monitor.setWarningDistance(150);

        assertTrue(monitor.isTooClose());
        assertEquals(5, monitor.secondsNearby());
        assertEquals(3, monitor.size());
        assertEquals(2, monitor.timeAt(0));
        assertEquals(130, monitor.distanceAt(2));
    }

    @Test
    public void equalMonitorsHaveEqualHashCodes() {
        SafetyMonitor first = new SafetyMonitor1();
        SafetyMonitor second = new SafetyMonitor1();
        first.record(2, 80);
        second.record(2, 80);
        first.setWarningDistance(120);
        second.setWarningDistance(120);

        assertTrue(first.equals(first));
        assertTrue(first.equals(second));
        assertTrue(second.equals(first));
        assertEquals(first.hashCode(), second.hashCode());
        assertFalse(first.equals(null));
        assertFalse(first.equals("SafetyMonitor"));
    }

    @Test
    public void equalityChecksLimitAndHistory() {
        SafetyMonitor monitor = new SafetyMonitor1();
        monitor.record(2, 80);

        SafetyMonitor other = new SafetyMonitor1();
        assertFalse(monitor.equals(other));

        other.record(2, 81);
        assertFalse(monitor.equals(other));

        other.clear();
        other.record(3, 80);
        assertFalse(monitor.equals(other));

        other.clear();
        other.record(2, 80);
        other.setWarningDistance(101);
        assertFalse(monitor.equals(other));
    }

    @Test
    public void toStringShowsWarningDistanceAndReadingsInOrder() {
        SafetyMonitor monitor = new SafetyMonitor1();
        assertEquals("SafetyMonitor[warningDistance=100 cm, readings=[]]",
                monitor.toString());

        monitor.setWarningDistance(125);
        monitor.record(2, 150);
        monitor.record(5, 90);

        assertEquals("SafetyMonitor[warningDistance=125 cm, "
                + "readings=[(2 s, 150 cm), (5 s, 90 cm)]]",
                monitor.toString());
        assertEquals(2, monitor.size());
    }
}