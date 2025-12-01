/**
 * Demo application for BMI Calculator.
 */
public class Main {

    public static void main(String[] args) {
        // Example from original code: weight=80kg, height=1.52m
        BMICalculator calculator = new BMICalculator(80, 1.52);

        System.out.println("=== BMI Calculator Demo ===\n");

        // Display results
        System.out.println("Weight: " + calculator.getWeight() + " kg");
        System.out.println("Height: " + calculator.getHeight() + " m");
        System.out.println("BMI: " + String.format("%.2f", calculator.getBmi()));
        System.out.println("Category: " + calculator.getCategory().getDisplayName());
        System.out.println("Info: " + calculator.getCategory().getDescription());

        System.out.println("\n--- Testing with different values ---\n");

        // Test all categories
        testBMI(50, 1.75);  // Underweight
        testBMI(70, 1.75);  // Normal
        testBMI(85, 1.75);  // Overweight
        testBMI(100, 1.70); // Obese
    }

    private static void testBMI(double weight, double height) {
        BMICalculator calc = new BMICalculator(weight, height);
        System.out.printf("Weight: %.0fkg, Height: %.2fm -> %s%n",
                weight, height, calc.toString());
    }
}
