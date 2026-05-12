package lab2;

public class MainLab2 {
    public static void main(String[] args) {
        // Згідно з методичкою, змінні ініціалізуються у виконавчому методі
        String initialText = "Програмування на Java вимагає уважності, особливо при роботі з текстом та масивами.";
        char targetLetter = 'а';

        System.out.println("Початковий текст: " + initialText);
        System.out.println("Задана літера для сортування: '" + targetLetter + "'\n");

        StringBuffer textBuffer = new StringBuffer(initialText);
        TextProcessor processor = new TextProcessor();

        try {
            StringBuffer sortedResult = processor.processText(textBuffer, targetLetter);
            System.out.println("Відсортовані слова (за зростанням кількості літер '" + targetLetter + "'):");
            System.out.println(sortedResult.toString());
        } catch (Exception e) {
            System.err.println("Виникла виключна ситуація: " + e.getMessage());
        }
    }
}