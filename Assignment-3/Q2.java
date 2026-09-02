class InvalidAgeException extends Exception {

    public InvalidAgeException(String message) {
        super(message);
    }
}

class Q2 {

    static void checkAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException(
                    "Age must be 18 or above.");
        }

        System.out.println("Eligible to vote.");
    }

    public static void main(String[] args) {

        int age = 16;

        try {
            checkAge(age);
        } catch (InvalidAgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }

        System.out.println("Program continues normally.");
    }
}