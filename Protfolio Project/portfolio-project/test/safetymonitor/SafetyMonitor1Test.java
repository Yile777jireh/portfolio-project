package safetymonitor;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

import org.junit.Test;

/**
 * Tests the kernel and Standard methods of SafetyMonitor1.
 *
 * @author Yile Yang
 */
public class SafetyMonitor1Test {

    @Test
    public void constructorCreatesEmptyMonitor() {
        SafetyMonitor monitor = new SafetyMonitor1();

        assertEquals(0, monitor.size());
        assertEquals(100, monitor.warningDistance());
    }

    @Test
    public void recordKeepsReadingsInTimeOrder() {
        SafetyMonitor monitor = new SafetyMonitor1();

        monitor.record(0, 0);
        monitor.record(3, 150);
        monitor.record(8, 90);

        assertEquals(3, monitor.size());
        assertEquals(0, monitor.timeAt(0));
        assertEquals(0, monitor.distanceAt(0));
        assertEquals(3, monitor.timeAt(1));
        assertEquals(150, monitor.distanceAt(1));
        assertEquals(8, monitor.timeAt(2));
        assertEquals(90, monitor.distanceAt(2));
        assertEquals(100, monitor.warningDistance());
    }

    @Test
    public void changingWarningDistancePreservesHistory() {
        SafetyMonitor monitor = new SafetyMonitor1();
        monitor.record(2, 130);

        monitor.setWarningDistance(1);

        assertEquals(1, monitor.warningDistance());
        assertEquals(1, monitor.size());
        assertEquals(2, monitor.timeAt(0));
        assertEquals(130, monitor.distanceAt(0));
    }

    @Test
    public void clearResetsHistoryAndWarningDistance() {
        SafetyMonitor monitor = new SafetyMonitor1();
        monitor.record(4, 80);
        monitor.setWarningDistance(200);

        monitor.clear();

        assertEquals(0, monitor.size());
        assertEquals(100, monitor.warningDistance());

        monitor.record(0, 40);
        assertEquals(1, monitor.size());
        assertEquals(0, monitor.timeAt(0));
        assertEquals(40, monitor.distanceAt(0));
    }

    @Test
    public void newInstanceCreatesIndependentEmptyMonitor() {
        SafetyMonitor original = new SafetyMonitor1();
        original.record(4, 80);
        original.setWarningDistance(120);

        SafetyMonitor fresh = original.newInstance();

        assertNotSame(original, fresh);
        assertEquals(original.getClass(), fresh.getClass());
        assertEquals(0, fresh.size());
        assertEquals(100, fresh.warningDistance());

        fresh.record(1, 50);
        assertEquals(1, original.size());
        assertEquals(4, original.timeAt(0));
        assertEquals(80, original.distanceAt(0));
        assertEquals(120, original.warningDistance());
    }

    @Test
    public void transferFromReplacesDestinationAndResetsSource() {
        SafetyMonitor source = new SafetyMonitor1();
        source.record(2, 150);
        source.record(5, 90);
        source.setWarningDistance(125);

        SafetyMonitor destination = new SafetyMonitor1();
        destination.record(10, 400);
        destination.setWarningDistance(300);

        destination.transferFrom(source);

        assertEquals(2, destination.size());
        assertEquals(2, destination.timeAt(0));
        assertEquals(150, destination.distanceAt(0));
        assertEquals(5, destination.timeAt(1));
        assertEquals(90, destination.distanceAt(1));
        assertEquals(125, destination.warningDistance());

        assertEquals(0, source.size());
        assertEquals(100, source.warningDistance());

        source.record(0, 25);
        assertEquals(1, source.size());
        assertEquals(2, destination.size());
    }

    @Test
    public void transferFromEmptySourceKeepsItsCustomWarningDistance() {
        SafetyMonitor source = new SafetyMonitor1();
        source.setWarningDistance(75);

        SafetyMonitor destination = new SafetyMonitor1();
        destination.record(3, 60);

        destination.transferFrom(source);

        assertEquals(0, destination.size());
        assertEquals(75, destination.warningDistance());
        assertEquals(0, source.size());
        assertEquals(100, source.warningDistance());
    }
}