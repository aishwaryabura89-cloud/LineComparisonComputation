public class Main {

    public static void main(String[] args) {

        System.out.println(
                "Welcome to Line Comparison Computation Program"
        );
        Line line = new Line(2, 3, 6, 6);

        double length = line.calculateLength();

        System.out.println("Length of Line: " + length);
    }
}