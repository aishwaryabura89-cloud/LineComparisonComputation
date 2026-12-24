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

        if (line1.equals(line2)) {
            System.out.println("Both lines are equal.");
        } else {
            System.out.println("Both lines are not equal.");
        }
    }
}