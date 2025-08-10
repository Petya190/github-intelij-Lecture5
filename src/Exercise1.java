public class Exercise1 {
    public static int findSmallest(int a, int b, int c) {
        int smallest = a;

        if (b < smallest) {
            smallest = b;
        }

        if (c < smallest) {
            smallest = c;
        }

        return smallest;
    }

    public static void main(String[] args) {
        int num1 = 12, num2 = 5, num3 = 7;
        int smallest = findSmallest(num1, num2, num3);
        System.out.println("Най-малкото число е: " + smallest);
    }
}
