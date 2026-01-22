public class CirclePerimeter {
    private double radius;

    // Parameterized constructor
    public CirclePerimeter(double radius) {
        this.radius = radius;
    }

    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    public void print() {
        System.out.println("Radius: " + radius);
        System.out.println("Perimeter: " + perimeter());
    }

    public static void main(String[] args) {
        CirclePerimeter c1 = new CirclePerimeter(3);
        CirclePerimeter c2 = new CirclePerimeter(5.5);

        c1.print();
        c2.print();
    }
}
