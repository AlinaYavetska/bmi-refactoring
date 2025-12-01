/**
 * BMI (Body Mass Index) Calculator.
 *
 * Calculates BMI based on weight (kg) and height (m) and categorizes
 * the result according to WHO classification.
 *
 * @author Alina Yavetska
 */
public class BMICalculator {

    // WHO BMI classification thresholds
    private static final double UNDERWEIGHT_THRESHOLD = 18.5;
    private static final double NORMAL_THRESHOLD = 25.0;
    private static final double OVERWEIGHT_THRESHOLD = 30.0;

    private double weight;  // Weight in kilograms
    private double height;  // Height in meters
    private double bmi;     // Calculated BMI value

    /**
     * Creates a new BMI Calculator with the specified weight and height.
     *
     * @param weight Weight in kilograms (must be positive)
     * @param height Height in meters (must be positive)
     * @throws IllegalArgumentException if weight or height is not positive
     */
    public BMICalculator(double weight, double height) {
        validateWeight(weight);
        validateHeight(height);
        this.weight = weight;
        this.height = height;
        calculateBmi();
    }

    /**
     * Calculates BMI using the formula: weight / (height * height)
     */
    private void calculateBmi() {
        this.bmi = weight / (height * height);
    }

    /**
     * Validates that weight is a positive number.
     */
    private void validateWeight(double weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be positive. Got: " + weight);
        }
    }

    /**
     * Validates that height is a positive number.
     */
    private void validateHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be positive. Got: " + height);
        }
    }

    /**
     * Gets the current weight.
     * @return weight in kilograms
     */
    public double getWeight() {
        return weight;
    }

    /**
     * Sets a new weight and recalculates BMI.
     * @param weight new weight in kilograms (must be positive)
     * @throws IllegalArgumentException if weight is not positive
     */
    public void setWeight(double weight) {
        validateWeight(weight);
        this.weight = weight;
        calculateBmi();
    }

    /**
     * Gets the current height.
     * @return height in meters
     */
    public double getHeight() {
        return height;
    }

    /**
     * Sets a new height and recalculates BMI.
     * @param height new height in meters (must be positive)
     * @throws IllegalArgumentException if height is not positive
     */
    public void setHeight(double height) {
        validateHeight(height);
        this.height = height;
        calculateBmi();
    }

    /**
     * Gets the calculated BMI value.
     * @return BMI value
     */
    public double getBmi() {
        return bmi;
    }

    /**
     * Gets the BMI category based on WHO classification.
     * @return BMICategory enum value
     */
    public BMICategory getCategory() {
        if (bmi < UNDERWEIGHT_THRESHOLD) {
            return BMICategory.UNDERWEIGHT;
        } else if (bmi < NORMAL_THRESHOLD) {
            return BMICategory.NORMAL;
        } else if (bmi < OVERWEIGHT_THRESHOLD) {
            return BMICategory.OVERWEIGHT;
        } else {
            return BMICategory.OBESE;
        }
    }

    /**
     * Returns a formatted string with BMI value and category.
     * @return formatted BMI result
     */
    @Override
    public String toString() {
        return String.format("BMI: %.2f - %s", bmi, getCategory().getDisplayName());
    }
}
