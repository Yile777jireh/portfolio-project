package safetymonitor;

/**
 * Secondary methods for SafetyMonitor.
 *
 * @author Yile Yang
 */
public abstract class SafetyMonitorSecondary implements SafetyMonitor {

    @Override
    public final boolean isTooClose() {
        int count = this.size();
        return count > 0 && this.distanceAt(count - 1) <= this.warningDistance();
    }

    @Override
    public final boolean isApproachingFast(int cmPerSecond) {
        if (cmPerSecond <= 0) {
            throw new IllegalArgumentException("Approach rate must be positive.");
        }

        int count = this.size();
        if (count < 2) {
            return false;
        }

        int last = count - 1;
        long elapsed = (long) this.timeAt(last) - this.timeAt(last - 1);
        long drop = (long) this.distanceAt(last - 1) - this.distanceAt(last);

        return drop >= elapsed * cmPerSecond;
    }

    @Override
    public final int secondsNearby() {
        int count = this.size();
        if (count == 0) {
            return 0;
        }

        int last = count - 1;
        int limit = this.warningDistance();
        if (this.distanceAt(last) > limit) {
            return 0;
        }

        int first = last;
        while (first > 0 && this.distanceAt(first - 1) <= limit) {
            first--;
        }

        return this.timeAt(last) - this.timeAt(first);
    }

    @Override
    public final String toString() {
        StringBuilder result = new StringBuilder();
        result.append("SafetyMonitor[warningDistance=");
        result.append(this.warningDistance());
        result.append(" cm, readings=[");

        int count = this.size();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                result.append(", ");
            }
            result.append("(").append(this.timeAt(i)).append(" s, ");
            result.append(this.distanceAt(i)).append(" cm)");
        }

        return result.append("]]").toString();
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SafetyMonitor)) {
            return false;
        }

        SafetyMonitor other = (SafetyMonitor) obj;
        int count = this.size();
        if (count != other.size()
                || this.warningDistance() != other.warningDistance()) {
            return false;
        }

        for (int i = 0; i < count; i++) {
            if (this.timeAt(i) != other.timeAt(i)
                    || this.distanceAt(i) != other.distanceAt(i)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int hashCode() {
        final int multiplier = 31;
        int result = this.warningDistance();
        int count = this.size();

        for (int i = 0; i < count; i++) {
            result = multiplier * result + this.timeAt(i);
            result = multiplier * result + this.distanceAt(i);
        }
        return result;
    }
}