import java.util.ArrayList;

/**
 * This class is implementing a decrease and conquer algorithm to generate
 * all the palindromic sequence of a given length including maximum 3 letters
 */
public class Lab2 {


    public ArrayList<String> generatePalindromeSequences(int N) {
        if (N == 1) {
            ArrayList<String> base = new ArrayList<>();
            base.add("A");
            base.add("B");
            base.add("C");
            return base;
        } else if (N == 2) {
            ArrayList<String> base = new ArrayList<>();
            base.add("AA");
            base.add("BB");
            base.add("CC");
            return base;
        } else {
            ArrayList<String> palindrome = new ArrayList<String>();
            ArrayList<String> previous_palindrome = generatePalindromeSequences(N - 2);
            for (String item : previous_palindrome) {
                palindrome.add("A" + item + "A");
                palindrome.add("B" + item + "B");
                palindrome.add("C" + item + "C");
            }
            return palindrome;
        }
    }
}
