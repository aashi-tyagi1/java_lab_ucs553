public class Q1 {
    public static void main(String[] args) {

        // ArithmeticException
        try {
            int a = 10;
            int b = 0;
            int result = a / b;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("ArithmeticException: Cannot divide by zero.");
        }

        // ArrayIndexOutOfBoundsException
        try {
            int[] arr = {10, 20, 30};
            System.out.println("Element: " + arr[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: Invalid array index.");
        }

        // NumberFormatException
        try {
            String str = "abc";
            int num = Integer.parseInt(str);
            System.out.println("Number: " + num);
        }
        catch (NumberFormatException e) {
            System.out.println("NumberFormatException: Invalid number format.");
        }

        finally {
            System.out.println("Exception handling completed.");
        }
    }
}