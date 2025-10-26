import java.util.Iterator;

public class PrimesGenerator implements Iterable<Integer> {
    private int count;

    public PrimesGenerator(int count) {
        this.count = count;
    }

    private boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            private int current = 2;
            private int generated = 0;

            @Override
            public boolean hasNext() {
                return generated < count;
            }

            @Override
            public Integer next() {
                while (!isPrime(current)) {
                    current++;
                }
                int prime = current;
                current++;
                generated++;
                return prime;
            }
        };
    }
}