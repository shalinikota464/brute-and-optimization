
public class Main {
    public static void main(String[] args) {
        int a[] = {-5, 2, 3, -1, 4, -8, 6};

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < a.length; i++) {
            int sum = 0;

            for (int j = i; j < a.length; j++) {
                sum = sum + a[j];

                if (sum > max) {
                    max = sum;
                }
            }
        }

        System.out.println("Maximum Profit: " + max);
    }
}
