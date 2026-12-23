package util;

public final class Guard {

    private Guard() {
    }

    public static String requireText(String value,
                                     String field) {

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    field + " cannot be empty");
        }

        return value.strip();
    }

    public static int requirePositive(int value,
                                      String field) {

        if (value <= 0) {
            throw new IllegalArgumentException(
                    field + " must be positive");
        }

        return value;
    }

    public static double requireNonNegative(
            double value, String field) {

        if (!Double.isFinite(value) || value < 0) {
            throw new IllegalArgumentException(
                    field + " must be finite and non-negative");
        }

        return value;
    }

    public static double requirePercentage(double value) {

        if (!Double.isFinite(value) ||
                value < 0 || value > 100) {

            throw new IllegalArgumentException(
                    "Percentage must be between 0 and 100");
        }

        return value;
    }
}