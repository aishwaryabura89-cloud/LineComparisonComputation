
public class Line implements Comparable<Line> {

    private double x1;
    private double y1;
    private double x2;
    private double y2;

    public Line(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    public double calculateLength() {

        double xDifference = x2 - x1;
        double yDifference = y2 - y1;

        return Math.sqrt(
                Math.pow(xDifference, 2) +
                        Math.pow(yDifference, 2)
        );
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Line)) {
            return false;
        }

        Line other = (Line) obj;

        return Double.compare(
                this.calculateLength(),
                other.calculateLength()
        ) == 0;
    }

    @Override
    public int compareTo(Line other) {

        return Double.compare(
                this.calculateLength(),
                other.calculateLength()
        );
    }
    @Override
    public int hashCode() {
        return Double.hashCode(calculateLength());
    }
}
