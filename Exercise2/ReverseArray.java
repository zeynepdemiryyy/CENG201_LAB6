import java.util.Arrays;

public class ReverseArray {
    public static void reverseArray(int[] arr, int left, int right) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }
        if (left < 0 || right >= arr.length || left > arr.length || right < -1) {
            throw new IndexOutOfBoundsException("Invalid left/right indices.");
        }
        if (left >= right) {
            return;
        }

        int temporary = arr[left];
        arr[left] = arr[right];
        arr[right] = temporary;

        reverseArray(arr, left + 1, right - 1);
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original array: " + Arrays.toString(numbers));
        reverseArray(numbers, 0, numbers.length - 1);
        System.out.println("Reversed array: " + Arrays.toString(numbers));
    }
}
