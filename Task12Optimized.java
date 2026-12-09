
public class Task12Optimized {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4};

        long result[] = new long[a.length];

        long prefix = 1;

        for (int i = 0; i < a.length; i++) {
            result[i] = prefix;
            prefix = prefix * a[i];
        }

        long suffix = 1;

        for (int i = a.length - 1; i >= 0; i--) {
            result[i] = result[i] * suffix;
            suffix = suffix * a[i];
        }

        System.out.print("Product Array: ");

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
