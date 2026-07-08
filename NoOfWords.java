public class NoOfWords {
    public static void main(String[] args) {
        String s = "Hello from java programming";
        
        int WordCount = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 32) { // ASCII value of space
                WordCount++;
            }
        }

        System.out.println(WordCount + 1);
    }
}