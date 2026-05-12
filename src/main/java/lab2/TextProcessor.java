package lab2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TextProcessor {

    public StringBuffer processText(StringBuffer text, char target) throws Exception {
        if (text == null || text.length() == 0) {
            throw new Exception("Текст не може бути порожнім або null");
        }

        List<StringBuffer> words = new ArrayList<>();
        StringBuffer currentWord = new StringBuffer();

        // Розбиваємо текст на слова по літерах (щоб не використовувати String.split)
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isLetter(c)) {
                currentWord.append(c);
            } else {
                if (currentWord.length() > 0) {
                    words.add(currentWord);
                    currentWord = new StringBuffer();
                }
            }
        }
        if (currentWord.length() > 0) {
            words.add(currentWord);
        }

        // Сортуємо слова за кількістю цільової літери
        words.sort(new Comparator<StringBuffer>() {
            @Override
            public int compare(StringBuffer word1, StringBuffer word2) {
                int count1 = countLetterOccurrences(word1, target);
                int count2 = countLetterOccurrences(word2, target);
                return Integer.compare(count1, count2);
            }
        });

        // Збираємо результат назад у StringBuffer
        StringBuffer resultBuffer = new StringBuffer();
        for (int i = 0; i < words.size(); i++) {
            resultBuffer.append(words.get(i));
            if (i < words.size() - 1) {
                resultBuffer.append(" ");
            }
        }

        return resultBuffer;
    }

    private int countLetterOccurrences(StringBuffer word, char target) {
        int count = 0;
        char lowerTarget = Character.toLowerCase(target);

        for (int i = 0; i < word.length(); i++) {
            if (Character.toLowerCase(word.charAt(i)) == lowerTarget) {
                count++;
            }
        }
        return count;
    }
}