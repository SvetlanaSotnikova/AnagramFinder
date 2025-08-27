package app.domain;

import java.util.Arrays;

public class SortedLetters implements SignatureStrategy {
    @Override
    public String signature(String word) {
        if (word == null) {
            return null;
        }
        char[] chars = word.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}
