# BMI Calculator - Code Review & Refactoring

## Original Code (Before Refactoring)

```java
//TIP To Run code, press or
// click the icon in the gutter.
public class Main {
    public static void main(String[] args) {
        humanIMB humanIMB = new humanIMB(80,1.52);
        System.out.println(humanIMB.Result());
    }
}

class humanIMB {
    public double W; //Weight Human
    public double H; // Height Human
    private static double imb;

    public humanIMB(double w, double h) {
        W = w;
        H = h;
        imb = W / (H * H);
    }

    public double takeW() {
        return W;
    }

    public void putW(double w) {
        W = w;
        imb = W / (H * H);
    }

    public double takeH() {
        return H;
    }

    public void putH(double h) {
        H = h;
        imb = W / (H * H);
    }

    public static double takeImt() {
        return imb;
    }

    public static String Result() {
        String string = null;
        if (imb >= 18.5 & imb < 25) {
            string = "Norm";
        }
        if (imb >= 25 & imb < 30) {
            string = "Warning!";
        }
        if (imb >= 30) {
            string = "Fat";
        }
        if (imb < 18.5) {
            string = "Deficit";
        }
        return string;
    }
}
```

---

## Code Review - Issues Found (20 issues)

### 1. Wrong class naming convention
**Problem:** Class name `humanIMB` starts with lowercase letter.
**Rule:** Java classes should use PascalCase (UpperCamelCase).
**Fix:** Rename to `HumanBMI`.

### 2. Wrong abbreviation IMB instead of BMI
**Problem:** "IMB" is incorrect; the correct term is "BMI" (Body Mass Index).
**Fix:** Use correct abbreviation `BMI` everywhere.

### 3. Public fields violate encapsulation
**Problem:** Fields `W` and `H` are declared as `public`.
**Rule:** Fields should be `private` to protect data integrity (encapsulation principle).
**Fix:** Change to `private double weight;` and `private double height;`

### 4. Field names don't follow naming conventions
**Problem:** `W` and `H` are single uppercase letters.
**Rule:** Field names should be descriptive and use camelCase.
**Fix:** Rename to `weight` and `height`.

### 5. Static field `imb` causes shared state bug
**Problem:** `private static double imb` - using `static` means ALL instances share the same BMI value!
**Example of bug:**
```java
humanIMB person1 = new humanIMB(80, 1.80);  // BMI = 24.7
humanIMB person2 = new humanIMB(100, 1.60); // BMI = 39.1
System.out.println(person1.Result()); // Prints "Fat" instead of "Norm"!
```
**Fix:** Remove `static` modifier: `private double bmi;`

### 6. Non-standard getter naming
**Problem:** Methods `takeW()`, `takeH()`, `takeImt()` don't follow JavaBean conventions.
**Rule:** Getters should be named `getFieldName()`.
**Fix:** Rename to `getWeight()`, `getHeight()`, `getBmi()`.

### 7. Non-standard setter naming
**Problem:** Methods `putW()`, `putH()` don't follow JavaBean conventions.
**Rule:** Setters should be named `setFieldName()`.
**Fix:** Rename to `setWeight()`, `setHeight()`.

### 8. Static method `Result()` should be instance method
**Problem:** `Result()` is static but logically belongs to each instance.
**Fix:** Remove `static` modifier.

### 9. Method name `Result()` starts with uppercase
**Problem:** Method names should use camelCase starting with lowercase.
**Fix:** Rename to `getResult()` or `getCategory()`.

### 10. Using `&` instead of `&&` for logical AND
**Problem:** `if (imb >= 18.5 & imb < 25)` uses bitwise AND instead of logical AND.
**Issue:** `&` evaluates both sides even if first is false (no short-circuit evaluation).
**Fix:** Use `&&` for logical operations.

### 11. Code duplication - BMI formula repeated 3 times
**Problem:** Formula `W / (H * H)` appears in constructor, `putW()`, and `putH()`.
**Rule:** DRY principle - Don't Repeat Yourself.
**Fix:** Create private method `calculateBmi()` and call it from all places.

### 12. No input validation
**Problem:** No checks for invalid input (negative weight/height, zero height).
**Risk:** Division by zero if height = 0; meaningless results for negative values.
**Fix:** Add validation in constructor and setters:
```java
if (weight <= 0 || height <= 0) {
    throw new IllegalArgumentException("Weight and height must be positive");
}
```

### 13. Magic numbers without explanation
**Problem:** Numbers `18.5`, `25`, `30` appear without context.
**Fix:** Define as named constants:
```java
private static final double UNDERWEIGHT_THRESHOLD = 18.5;
private static final double NORMAL_THRESHOLD = 25.0;
private static final double OVERWEIGHT_THRESHOLD = 30.0;
```

### 14. Variable initialization `String string = null`
**Problem:** Initializing to `null` can lead to NullPointerException if logic is incomplete.
**Fix:** Use `else-if` chain with final `else`, or initialize with default value.

### 15. Poor variable naming
**Problem:** `String string` is meaningless name.
**Fix:** Use descriptive name like `category` or `result`.

### 16. Multiple classes in one file
**Problem:** `Main` and `humanIMB` classes are in the same file.
**Rule:** Each public class should be in its own file.
**Fix:** Create separate `BMICalculator.java` file.

### 17. Unnecessary IDE-specific comments
**Problem:** `//TIP To Run code, press...` is IDE-generated noise.
**Fix:** Remove IDE-specific comments.

### 18. Inconsistent/unprofessional output messages
**Problem:** "Fat" is unprofessional and potentially offensive medical terminology.
**Fix:** Use proper medical terms: "Underweight", "Normal", "Overweight", "Obese".

### 19. No JavaDoc documentation
**Problem:** No documentation explaining class purpose, method parameters, or return values.
**Fix:** Add JavaDoc comments for public API.

### 20. Inefficient if-statements structure
**Problem:** Using multiple separate `if` statements instead of `else-if` chain.
**Issue:** All conditions are checked even after a match is found.
**Fix:** Use `else-if` chain or switch expression (Java 14+).

---

## Refactored Code

See `src/` folder for refactored implementation:
- `Main.java` - Entry point with demo
- `BMICalculator.java` - Refactored BMI calculator class
- `BMICategory.java` - Enum for BMI categories

---

## Summary of Changes

| Aspect | Before | After |
|--------|--------|-------|
| Class name | `humanIMB` | `BMICalculator` |
| Fields | `public W, H` | `private weight, height` |
| Static bug | `static imb` | instance field `bmi` |
| Methods | `takeW(), putW()` | `getWeight(), setWeight()` |
| Validation | None | Full validation |
| Constants | Magic numbers | Named constants |
| Documentation | None | JavaDoc |
| Categories | Strings | Enum |

---

## Author
Refactoring by: Alina Yavetska
