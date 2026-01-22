public class RectangleArea {
    private double length;
    private double width;

    public RectangleArea(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double area() {
        return length * width;
    }

    public static void main(String[] args) {
        RectangleArea rect1 = new RectangleArea(5, 3);
        RectangleArea rect2 = new RectangleArea(7.5, 2.4);

        System.out.println("Area of rect1: " + rect1.area());
        System.out.println("Area of rect2: " + rect2.area());
    }
}
