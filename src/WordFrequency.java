import java.util.*;

public class WordFrequency {
    public static void main(String[] args) {
        String text = "The quick brown fox jumps over the lazy dog. The fox is quick and the dog is lazy.";

        // Разделяем строку на слова, учитывая регистр
        String[] words = text.split("\\W+");

        // Используем HashMap для подсчета частоты
        Map<String, Integer> frequencyMap = new HashMap<>();

        for (String word : words) {
            if (!word.isEmpty()) {
                frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
            }
        }

        // Выводим результат
        System.out.println("Частота встречаемости слов:");
        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}