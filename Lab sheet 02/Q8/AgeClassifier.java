public class AgeClassifier {
    private int age;

    // Constructor accepts age
    public AgeClassifier(int age) {
        this.age = age;
    }

    public void classify() {
        if (age < 0) {
            System.out.println("Invalid age");
        } else if (age < 13) {
            System.out.println(age + " years: Child");
        } else if (age <= 19) {
            System.out.println(age + " years: Teenager");
        } else {
            System.out.println(age + " years: Adult");
        }
    }

    public static void main(String[] args) {
        AgeClassifier a1 = new AgeClassifier(8);
        AgeClassifier a2 = new AgeClassifier(15);
        AgeClassifier a3 = new AgeClassifier(25);
        AgeClassifier a4 = new AgeClassifier(-2);

        a1.classify();
        a2.classify();
        a3.classify();
        a4.classify();
    }
}
