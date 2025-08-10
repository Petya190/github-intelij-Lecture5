public class Exercise2 {
    public static double findAverage(double a, double b, double c) {
        return (a + b + c) / 3;
    }

    public static void main(String[] args) {
        double num1 = 19, num2 = 7, num3 = 4;
        double average = findAverage(num1, num2, num3);
        System.out.println("Средната стойност е : " + average);
    }
}
