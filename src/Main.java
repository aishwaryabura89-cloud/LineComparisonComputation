
public class Main {

    public static void main(String[] args) {

        System.out.println(
                "Welcome to Line Comparison Computation Program"
        );

        Point point1 = new Point(2, 3);
        Point point2 = new Point(6, 6);

        Point point3 = new Point(1, 1);
        Point point4 = new Point(4, 5);

        Line line1 = new Line(point1, point2);
        Line line2 = new Line(point3, point4);

        System.out.println(
                "Length of Line 1: " + line1.calculateLength()
        );

        System.out.println(
                "Length of Line 2: " + line2.calculateLength()
        );

        if (line1.equals(line2)) {
            System.out.println("Both lines have equal lengths.");
        } else {
            System.out.println("Both lines have different lengths.");
        }

        int comparisonResult = line1.compareTo(line2);

        if (comparisonResult == 0) {
            System.out.println("Both lines are equal.");
        } else if (comparisonResult > 0) {
            System.out.println("Line 1 is greater than Line 2.");
        } else {
            System.out.println("Line 1 is less than Line 2.");
        }

        System.out.println("Thank You");
    }
}
