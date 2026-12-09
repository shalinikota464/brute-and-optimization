
public class Task12BruteForce {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 4};

        long result[] = new long[a.length];

        for (int i = 0; i < a.length; i++) {
            long product = 1;

            for (int j = 0; j < a.length; j++) {
                if (i != j) {
                    product = product * a[j];
                }
            }

            result[i] = product;
        }

        System.out.print("Product Array: ");

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
