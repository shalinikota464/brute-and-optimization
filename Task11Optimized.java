
import java.util.ArrayDeque;
import java.util.Deque;

public class Task11Optimized {
    public static void main(String[] args) {
        int a[] = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;

        Deque<Integer> dq = new ArrayDeque<>();

        System.out.print("Maximum Elements: ");

        for (int i = 0; i < a.length; i++) {

            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            while (!dq.isEmpty() &&
                   a[dq.peekLast()] <= a[i]) {
                dq.pollLast();
            }

            dq.addLast(i);

            if (i >= k - 1) {
                System.out.print(a[dq.peekFirst()] + " ");
            }
        }
    }
}
