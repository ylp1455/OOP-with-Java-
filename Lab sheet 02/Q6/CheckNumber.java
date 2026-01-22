public class CheckNumber {
    private int number;

    // Constructor accepts a number and checks sign
    public CheckNumber(int number) {
        this.number = number;
    }

    public void check() {
        if (number > 0) {
            System.out.println(number + " is positive");
        } else if (number < 0) {
            System.out.println(number + " is negative");
        } else {
            System.out.println("Number is zero");
        }
    }

    public static void main(String[] args) {
        CheckNumber n1 = new CheckNumber(10);
        CheckNumber n2 = new CheckNumber(-5);
        CheckNumber n3 = new CheckNumber(0);

        n1.check();
        n2.check();
        n3.check();
    }
}
