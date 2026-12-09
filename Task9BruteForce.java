
public class Task9BruteForce {
    public static void main(String[] args) {
        int a[] = {100, 4, 200, 1, 3, 2, 5};

        int max = 0;
        int start = 0;

        for (int i = 0; i < a.length; i++) {
            int current = a[i];
            int count = 1;

            while (true) {
                boolean found = false;

                for (int j = 0; j < a.length; j++) {
                    if (a[j] == current + 1) {
                        current++;
                        count++;
                        found = true;
                        break;
                    }
                }

                if (found == false) {
                    break;
                }
            }

            if (count > max) {
                max = count;
                start = a[i];
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < max; i++) {
            System.out.print(start + i);

            if (i < max - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("Length: " + max);
    }
}
