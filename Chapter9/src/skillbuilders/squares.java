package skillbuilders;
import java.util.Scanner;
import java.util.Arrays;

public class squares {
    private static final int DEFAULT_CAPACITY = 5;
    private static final int SQUARE_EXPONENT = 2;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int arraySize = promptUserForArraySize(scanner);
        scanner.close();

        int[] indexSquaresArray = initializeIntegerArray(arraySize);
        populateArrayWithIndexSquares(indexSquaresArray);
        displayArrayElements(indexSquaresArray);
    }

    private static int promptUserForArraySize(Scanner scanner) {
        System.out.print("Enter how many numbers you want to square (or press Enter for default " + DEFAULT_CAPACITY + "): ");
        String userInput = scanner.nextLine().trim();

        if (userInput.isEmpty()) {
            return DEFAULT_CAPACITY;
        }

        return parseAndValidateSize(userInput);
    }

    private static int parseAndValidateSize(String input) {
        try {
            int parsedValue = Integer.parseInt(input);
            if (parsedValue <= 0) {
                System.out.println("Size must be positive. Using default: " + DEFAULT_CAPACITY);
                return DEFAULT_CAPACITY;
            }
            return parsedValue; 
        } catch (NumberFormatException e) { 
            System.out.println("Invalid number. Using default: " + DEFAULT_CAPACITY);
            return DEFAULT_CAPACITY;
        }
    }

    private static int[] initializeIntegerArray(int size) {
        return new int[size];
    }

    private static void populateArrayWithIndexSquares(int[] array) {
        for (int i = 0; i < array.length; i++) {
            
            array[i] = (int) Math.pow(i, SQUARE_EXPONENT);
        }
    }

    private static void displayArrayElements(int[] array) {
        System.out.println("\nArray contents: " + Arrays.toString(array));
        for (int i = 0; i < array.length; i++) {
            System.out.println("Index " + i + ": " + array[i]);
        }
    }
}
