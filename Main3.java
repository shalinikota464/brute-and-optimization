
public class Main3 {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 5, 6, 7};
        int n = 7;

        long expected = (long) n * (n + 1) / 2;

        long actual = 0;

        for (int i = 0; i < a.length; i++) {
            actual = actual + a[i];
        }

        long missing = expected - actual;

        System.out.println("Missing ID: " + missing);
    }
}
