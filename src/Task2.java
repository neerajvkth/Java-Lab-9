public class Task2 {

    static void checkValue(int value) {
        if (value == 0) {
            throw new ArithmeticException("Value is zero");
        } else if (value < 0) {
            throw new ArrayIndexOutOfBoundsException("Value is negative");
        }
    }

    public static void main(String[] args) {
        int[] testValues = {1, 0, -1};

        for (int value : testValues) {
            try {
                checkValue(value);
                System.out.println("No exception for value: " + value);
            } catch (ArithmeticException e) {
                System.out.println("ArithmeticException: " + e.getMessage());
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
            } finally {
                System.out.println("Finally block happened");
            }
        }
    }
}