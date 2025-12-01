/**
 * Enum representing BMI (Body Mass Index) categories according to WHO classification.
 */
public enum BMICategory {
    UNDERWEIGHT("Underweight", "BMI is below 18.5"),
    NORMAL("Normal", "BMI is between 18.5 and 24.9"),
    OVERWEIGHT("Overweight", "BMI is between 25 and 29.9"),
    OBESE("Obese", "BMI is 30 or higher");

    private final String displayName;
    private final String description;

    BMICategory(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
