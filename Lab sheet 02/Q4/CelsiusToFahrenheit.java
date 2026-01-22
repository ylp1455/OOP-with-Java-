public class CelsiusToFahrenheit {
    private double celsius;

    // Parameterized constructor
    public CelsiusToFahrenheit(double celsius) {
        this.celsius = celsius;
    }

    public double toFahrenheit() {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    public void print() {
        System.out.println(celsius + " °C = " + toFahrenheit() + " °F");
    }

    public static void main(String[] args) {
        CelsiusToFahrenheit t1 = new CelsiusToFahrenheit(0);
        CelsiusToFahrenheit t2 = new CelsiusToFahrenheit(37);

        t1.print();
        t2.print();
    }
}
