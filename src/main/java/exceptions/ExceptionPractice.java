package exceptions;

public class ExceptionPractice {

    // Method 1: Exception is thrown and propagated to caller
    static void methodA(int x) throws Exception {
        if (x < 0) {
            throw new Exception("Negative value not allowed");
        }
        System.out.println("methodA executed successfully");
    }

    // Method 2: Exception is caught and re-thrown
    static void methodB(int x) throws Exception {
        try {
            methodA(x);
        } catch (Exception e) {
            System.out.println("Exception caught in methodB");
            throw e;   // re-throwing same exception
        }
    }

    // Main method: final handler
    public static void main(String[] args) {
        try {
            methodB(-5);
        } catch (Exception e) {
            System.out.println("Exception handled in main");
            System.out.println("Message: " + e.getMessage());
        }
    }
}
