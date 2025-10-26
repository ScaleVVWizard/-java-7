import java.util.*;

public class PrimesGeneratorTest {
    public static void main(String[] args) {
        int n = 10;
        PrimesGenerator generator = new PrimesGenerator(n);

        List<Integer> primes = new ArrayList<>();
        for (int prime : generator) {
            primes.add(prime);
        }

        System.out.println("Простые числа в прямом порядке:");
        System.out.println(primes);

        System.out.println("Простые числа в обратном порядке:");
        List<Integer> reversed = new ArrayList<>(primes);
        Collections.reverse(reversed);
        System.out.println(reversed);
    }
}