
public class Main {

    public static void main(String[] args) {

        System.out.println(
                "Welcome to Line Comparison Computation Program"
        );

        Line line1 = new Line(2, 3, 6, 6);
        Line line2 = new Line(1, 1, 4, 5);

        System.out.println(
                "Length of Line 1: " + line1.calculateLength()
        );

        System.out.println(
                "Length of Line 2: " + line2.calculateLength()
        );

        // UC2: Check equality using equals()
        if (line1.equals(line2)) {
            System.out.println("Both lines have equal lengths.");
        } else {
            System.out.println("Both lines have different lengths.");
        }

        // UC3: Compare lines using compareTo()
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
