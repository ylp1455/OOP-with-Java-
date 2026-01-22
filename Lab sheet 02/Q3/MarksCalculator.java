public class MarksCalculator {
    private final double s1, s2, s3;

    public MarksCalculator(double s1, double s2, double s3) {
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
    }

    private double total() {
        return s1 + s2 + s3;
    }

    private double percentage() {
        return (total() / 300) * 100;
    }

    public void print() {
        System.out.println("Subject 1: " + s1);
        System.out.println("Subject 2: " + s2);
        System.out.println("Subject 3: " + s3);
        System.out.println("Total: " + total());
        System.out.println("Percentage: " + percentage() + "%");
    }

    public static void main(String[] args) {
        MarksCalculator student1 = new MarksCalculator(85.5, 92.0, 78.5);
        MarksCalculator student2 = new MarksCalculator(75.0, 88.5, 91.0);

        System.out.println("Student 1:");
        student1.print();
        System.out.println();

        System.out.println("Student 2:");
        student2.print();
    }
}
