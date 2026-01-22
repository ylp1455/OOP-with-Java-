public class MarksCalculator {
    private double subject1;
    private double subject2;
    private double subject3;
    private double total;
    private double percentage;
    
    // Parameterized constructor
    public MarksCalculator(double subject1, double subject2, double subject3) {
        this.subject1 = subject1;
        this.subject2 = subject2;
        this.subject3 = subject3;
        calculateTotal();
        calculatePercentage();
    }
    
    // Method to calculate total marks
    private void calculateTotal() {
        total = subject1 + subject2 + subject3;
    }
    
    // Method to calculate percentage
    private void calculatePercentage() {
        percentage = (total / 300) * 100;
    }
    
    // Method to display results
    public void displayResults() {
        System.out.println("Subject 1 Marks: " + subject1);
        System.out.println("Subject 2 Marks: " + subject2);
        System.out.println("Subject 3 Marks: " + subject3);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
    }
    
    public static void main(String[] args) {
        // Creating object using parameterized constructor
        MarksCalculator student1 = new MarksCalculator(85.5, 92.0, 78.5);
        
        System.out.println("Student Marks Details:");
        System.out.println("======================");
        student1.displayResults();
        
        System.out.println();
        
        // Another student example
        MarksCalculator student2 = new MarksCalculator(75.0, 88.5, 91.0);
        
        System.out.println("Student Marks Details:");
        System.out.println("======================");
        student2.displayResults();
    }
}
