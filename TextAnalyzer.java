import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Week 2 Exercise — String analysis (implement TODO methods).
 *
 * Compile: javac TextAnalyzer.java
 * Run:     java TextAnalyzer
 */
public class TextAnalyzer {

    public static int wordCount(String text) {
        int count = 0;
        for (String word : text.split("\\s+")){
            count++;
            
        }
        return count;
    }

    public static boolean isPalindrome(String token) {
        String trimmedLow = token.trim().toLowerCase();
        String reversed= "";
        for (int i = trimmedLow.length()-1; i>=0;i--){
            reversed += trimmedLow.charAt(i);
        }
        boolean isPal = reversed.equals(trimmedLow);
        return isPal;
    }

    public static int countOccurrences(String haystack, String needle) {
        int count = 0;
        int index = 0;
        while ((index = haystack.indexOf(needle, index)) != -1) {
            count++;
            index += needle.length();
        }
        return count;
    }

    public static void main(String[] args) throws IOException {
        Path p = Path.of("sample.txt");
        String body = Files.readString(p);
        System.out.println("words=" + wordCount(body));
        System.out.println("palindrome(Radar)=" + isPalindrome("Radar"));
        System.out.println("occurrences of 'QA'=" + countOccurrences(body, "QA"));
    }
}