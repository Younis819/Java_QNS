package hello;

// This is a placeholder file for the hello package.

public class StringReverser {

    // Method to reverse a string
    public String reverseString(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return new StringBuilder(input).reverse().toString();
    }
}