/**
 * Minimal CLI palindrome checker that ignores casing and non-alphanumeric characters.
 */
public final class PalindromeChecker {

    private PalindromeChecker() {
        // Utility class
    }

    /**
     * Returns true when {@code text} reads the same forward and backward once
     * casing is normalized and non-alphanumeric characters are skipped.
     *
     * @param text raw input, may be null
     * @return true if {@code text} is a palindrome
     */
    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }

        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            char leftChar = text.charAt(left);
            char rightChar = text.charAt(right);

            if (!Character.isLetterOrDigit(leftChar)) {
                left++;
                continue;
            }

            if (!Character.isLetterOrDigit(rightChar)) {
                right--;
                continue;
            }

            if (Character.toLowerCase(leftChar) != Character.toLowerCase(rightChar)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    /**
     * Reads the text to analyze from the command line arguments and prints the verdict.
     *
     * Example:
     * <pre>
     *   java PalindromeChecker Never odd or even
     * </pre>
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java PalindromeChecker <text to evaluate>");
            System.out.println("Example: java PalindromeChecker Never odd or even");
            return;
        }

        String input = String.join(" ", args);
        boolean result = isPalindrome(input);

        System.out.printf("\"%s\" %s a palindrome.%n", input, result ? "is" : "is not");
    }
}
