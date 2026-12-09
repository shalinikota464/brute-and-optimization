
import java.util.HashSet;

public class Task9Optimized {
    public static void main(String[] args) {
        int a[] = {100, 4, 200, 1, 3, 2, 5};

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < a.length; i++) {
            set.add(a[i]);
        }

        int max = 0;
        int start = 0;

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int current = num;
                int count = 1;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                if (count > max) {
                    max = count;
                    start = num;
                }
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
