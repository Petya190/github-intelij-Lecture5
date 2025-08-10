public class Exercise7 {

    public static void displayLastCharacter(String str) {
        if (str == null || str.isEmpty()) {
            System.out.println("Няма наличие на последен знак (string is empty).");
        } else {
            char lastChar = str.charAt(str.length() - 1);
            System.out.println("Последен знак: " + lastChar);
        }
    }
    public static void main(String[] args) {
        displayLastCharacter("Hello");
        displayLastCharacter("");
    }
}
