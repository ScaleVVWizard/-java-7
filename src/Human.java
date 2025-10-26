import java.util.*;

public class Human implements Comparable<Human> {
    private String fName;
    private String lName;
    private int age;

    public Human(String fName, String lName, int age) {
        this.fName = fName;
        this.lName = lName;
        this.age = age;
    }

    public String getfName() { return fName; }
    public String getlName() { return lName; }
    public int getAge() { return age; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Human human = (Human) obj;
        return age == human.age &&
                fName.equals(human.fName) &&
                lName.equals(human.lName);
    }

    @Override
    public int hashCode() {
        int result = fName != null ? fName.hashCode() : 0;
        result = 31 * result + (lName != null ? lName.hashCode() : 0);
        result = 31 * result + age;
        return result;
    }

    @Override
    public int compareTo(Human o) {
        if (this.equals(o))
            return 0;
        int rez = fName.compareToIgnoreCase(o.getfName());
        if (rez != 0)
            return rez;
        rez = lName.compareToIgnoreCase(o.getlName());
        if (rez != 0)
            return rez;
        else
            return age - o.getAge();
    }

    @Override
    public String toString() {
        return fName + " " + lName + " (" + age + ")";
    }
}

class HumanComparatorByLName implements Comparator<Human> {
    @Override
    public int compare(Human h1, Human h2) {
        return h1.getlName().compareToIgnoreCase(h2.getlName());
    }
}