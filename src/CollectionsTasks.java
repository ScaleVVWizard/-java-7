import java.util.*;

public class CollectionsTasks {
    public static void main(String[] args) {
        // a) Создайте массив из N чисел
        int n = 10;
        Integer[] array = new Integer[n];
        for (int i = 0; i < n; i++) {
            array[i] = (int) (Math.random() * 20) + 1;
        }
        System.out.println("a) Исходный массив: " + Arrays.toString(array));

        // b) На основе массива создайте список List
        List<Integer> list = new ArrayList<>(Arrays.asList(array));
        System.out.println("b) Список из массива: " + list);

        // c) Отсортируйте список в натуральном порядке
        Collections.sort(list);
        System.out.println("c) Отсортированный в натуральном порядке: " + list);

        // d) Отсортируйте список в обратном порядке
        Collections.sort(list, Collections.reverseOrder());
        System.out.println("d) Отсортированный в обратном порядке: " + list);

        // e) Перемешайте список
        Collections.shuffle(list);
        System.out.println("e) Перемешанный список: " + list);

        // f) Выполните циклический сдвиг на 1 элемент
        Collections.rotate(list, 1);
        System.out.println("f) Циклический сдвиг на 1: " + list);

        // g) Оставьте в списке только уникальные элементы
        Set<Integer> uniqueSet = new LinkedHashSet<>(list);
        List<Integer> uniqueList = new ArrayList<>(uniqueSet);
        System.out.println("g) Только уникальные элементы: " + uniqueList);

        // h) Оставьте в списке только дублирующиеся элементы
        List<Integer> duplicates = new ArrayList<>();
        Set<Integer> seen = new HashSet<>();
        for (Integer num : list) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }
        System.out.println("h) Только дублирующиеся элементы: " + duplicates);

        // i) Из списка получите массив
        Integer[] newArray = list.toArray(new Integer[0]);
        System.out.println("i) Массив из списка: " + Arrays.toString(newArray));
    }
}