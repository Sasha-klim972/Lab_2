package lab2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TextProcessorTest {

    @Test
    public void testProcessTextNormalSorting() throws Exception {
        TextProcessor processor = new TextProcessor();
        // У слові "раму" - 1 'м', "мила" - 1 'м', "мама" - 2 'м'.
        StringBuffer input = new StringBuffer("мама мила раму");
        char target = 'м';

        StringBuffer result = processor.processText(input, target);
        String resStr = result.toString();

        // Слово "мама" має стояти останнім, оскільки в ньому найбільше літер 'м'
        assertTrue(resStr.endsWith("мама"));
    }

    @Test
    public void testEmptyTextException() {
        TextProcessor processor = new TextProcessor();
        StringBuffer input = new StringBuffer("");
        char target = 'а';

        Exception exception = assertThrows(Exception.class, () -> {
            processor.processText(input, target);
        });

        assertEquals("Текст не може бути порожнім або null", exception.getMessage());
    }
}