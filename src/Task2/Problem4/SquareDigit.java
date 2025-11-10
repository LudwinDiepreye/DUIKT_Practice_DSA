package Task2.Problem4;

public class SquareDigit {
    public int squareDigits(int n) {
        StringBuilder result = new StringBuilder();
        String digits = String.valueOf(n);

        for (char c : digits.toCharArray()) {
            int digit = Character.getNumericValue(c);
            result.append(digit * digit);
        }

        return Integer.parseInt(result.toString());
    }
}