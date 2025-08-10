import java.util.Arrays;

public class Exercise5 {

    public static int findSecondLargest(int[] numbers) {
        if (numbers == null || numbers.length < 2) {
            throw new IllegalArgumentException("Масивът трябва да има поне 2 елемнта.");
        }

        Arrays.sort(numbers);
        return numbers[numbers.length - 2];
    }

    public static void main(String[] args) {
        int[] arr = {12, 5, 9, 12, 7};
        int secondLargest = findSecondLargest(arr);
        System.out.println("Второто най-голямо число е: " + secondLargest);
    }
}
