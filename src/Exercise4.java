public class Exercise4 {
    public static int countWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }

        String[] words = text.trim().split(" ");
        return words.length;
    }

    public static void main(String[] args) {
        String sentence = "Здравей свят, това е тест";
        int wordCount = countWords(sentence);
        System.out.println("Броя на думите е : " + wordCount);
    }
}
