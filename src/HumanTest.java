import java.util.*;

public class HumanTest {
    public static void main(String[] args) {
        // Создаем коллекцию людей
        Set<Human> humans = new HashSet<>();
        humans.add(new Human("Иван", "Петров", 25));
        humans.add(new Human("Петр", "Иванов", 30));
        humans.add(new Human("Мария", "Сидорова", 22));
        humans.add(new Human("Анна", "Петрова", 25));
        humans.add(new Human("Иван", "Смирнов", 28));

        // a) Выводим HashSet
        System.out.println("a) HashSet коллекция:");
        for (Human human : humans) {
            System.out.println(human);
        }
        System.out.println();

        // b) LinkedHashSet на основе существующей коллекции
        Set<Human> linkedHashSet = new LinkedHashSet<>(humans);
        System.out.println("b) LinkedHashSet коллекция:");
        for (Human human : linkedHashSet) {
            System.out.println(human);
        }
        System.out.println();

        // c) TreeSet на основе существующей коллекции (использует compareTo)
        Set<Human> treeSet = new TreeSet<>(humans);
        System.out.println("c) TreeSet коллекция (сортировка по compareTo):");
        for (Human human : treeSet) {
            System.out.println(human);
        }
        System.out.println();

        // d) TreeSet с компаратором HumanComparatorByLName
        Set<Human> treeSetByLName = new TreeSet<>(new HumanComparatorByLName());
        treeSetByLName.addAll(humans);
        System.out.println("d) TreeSet с компаратором по фамилии:");
        for (Human human : treeSetByLName) {
            System.out.println(human);
        }
        System.out.println();

        // e) TreeSet с анонимным компаратором по возрасту
        Set<Human> treeSetByAge = new TreeSet<>(new Comparator<Human>() {
            @Override
            public int compare(Human h1, Human h2) {
                return Integer.compare(h1.getAge(), h2.getAge());
            }
        });
        treeSetByAge.addAll(humans);
        System.out.println("e) TreeSet с анонимным компаратором по возрасту:");
        for (Human human : treeSetByAge) {
            System.out.println(human);
        }
    }
}