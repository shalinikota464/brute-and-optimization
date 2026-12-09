
public class TwoPointers {
    public static void main(String[] args) {

        int[] arr = {0, 15, 0, 25, 40, 0, 10};

        int j = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {

                int temp = arr[i];

                arr[i] = arr[j];

                arr[j] = temp;

                j++;
            }
        }

        System.out.print("Result: ");

        for (int i = 0; i < arr.length; i++) {

            System.out.print(arr[i] + " ");
        }
    }
}
