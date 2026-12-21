package shop.steps;

import io.cucumber.java.ParameterType;

/**
 * Custom Cucumber Expression parameter types (Task 2C).
 *
 * - {money} parses a dollar amount written like "$12.50" or "$5" into a Double.
 * - {code}  matches a discount-code-shaped token such as SAVE10, SAVE20 or NOCODE.
 */
public class ParameterTypes {

    @ParameterType("-?\\$\\d+(?:\\.\\d{1,2})?")
    public Double money(String value) {
        return Double.parseDouble(value.replace("$", ""));
    }

    @ParameterType("[A-Z][A-Z0-9]*")
    public String code(String value) {
        return value;
    }
}
