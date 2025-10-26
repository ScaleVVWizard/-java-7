import java.util.*;

public class MapUtils {
    public static <K, V> Map<V, Collection<K>> swapMap(Map<K, V> originalMap) {
        Map<V, Collection<K>> swappedMap = new HashMap<>();

        for (Map.Entry<K, V> entry : originalMap.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();

            // Если значение уже есть в новой мапе, добавляем ключ в коллекцию
            if (!swappedMap.containsKey(value)) {
                swappedMap.put(value, new ArrayList<>());
            }
            swappedMap.get(value).add(key);
        }

        return swappedMap;
    }

    public static void main(String[] args) {
        // Тестируем метод
        Map<String, Integer> originalMap = new HashMap<>();
        originalMap.put("apple", 1);
        originalMap.put("banana", 2);
        originalMap.put("cherry", 1);
        originalMap.put("date", 3);
        originalMap.put("elderberry", 2);

        System.out.println("Исходная Map:");
        System.out.println(originalMap);

        Map<Integer, Collection<String>> swappedMap = swapMap(originalMap);

        System.out.println("\nMap после замены ключей и значений:");
        System.out.println(swappedMap);
    }
}