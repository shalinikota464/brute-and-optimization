
public class BubbleSort{
    public static void main(String[] args) {

        int[] salary = {45000, 65000, 35000, 90000, 65000, 80000};

        for (int i = 0; i < salary.length; i++) {

            for (int j = 0; j < salary.length - 1 - i; j++) {

                if (salary[j] > salary[j + 1]) {

                    int temp = salary[j];

                    salary[j] = salary[j + 1];

                    salary[j + 1] = temp;
                }
            }
        }

        for (int i = salary.length - 2; i >= 0; i--) {

            if (salary[i] != salary[salary.length - 1]) {

                System.out.println("Second Highest Salary: " + salary[i]);
                break;
            }
        }
    }
}
