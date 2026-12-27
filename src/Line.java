
public class Line implements Comparable<Line> {

    private Point startPoint;
    private Point endPoint;

    public Line(Point startPoint, Point endPoint) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
    }

    public double calculateLength() {

        double xDifference = endPoint.getX() - startPoint.getX();
        double yDifference = endPoint.getY() - startPoint.getY();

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
