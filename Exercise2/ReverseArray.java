import java.util.Arrays;

// Reverses an array in place by swapping its outer elements recursively.
public class ReverseArray {
    public static void reverseArray(int[] arr, int left, int right) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }
        if (left < 0 || right >= arr.length || left > arr.length || right < -1) {
            throw new IndexOutOfBoundsException("Invalid left/right indices.");
        }

        // Base case: all pairs have been swapped when the indices meet or cross.
        if (left >= right) {
            return;
        }

        // Swap the two elements at the current ends of the unsolved section.
        int temporary = arr[left];
        arr[left] = arr[right];
        arr[right] = temporary;

        // Recur inward; no loop or second array is required.
        reverseArray(arr, left + 1, right - 1);
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original array: " + Arrays.toString(numbers));
        reverseArray(numbers, 0, numbers.length - 1);
        System.out.println("Reversed array: " + Arrays.toString(numbers));
    }
}
