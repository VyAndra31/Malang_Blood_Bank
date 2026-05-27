package utilities;

public class InputValidator {
    public static boolean isNotEmpty(String input) {
        return input != null && !input.trim().isEmpty();
    }

    public static boolean isPositiveNumber(int number) {
        return number > 0;
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("\\d{10,13}");
    }

    public static boolean isValidAge(int age) {
        return age >= 17;
    }

    public static boolean isValidWeight(double weight) {
        return weight >= 45.0;
    }
}