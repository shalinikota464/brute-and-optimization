import java.util.LinkedHashSet;

public class Optimized {
    public static void main(String[] args) {
        int[] arr = {101 , 205 , 301 , 205 , 405 , 101 , 501};

        LinkedHashSet<Integer> seen = new LinkedHashSet<>();
        LinkedHashSet<Integer> duplicate = new LinkedHashSet<>();

        for(int i = 0 ; i < arr.length ; i++){
            if(!seen.add(arr[i])){
                duplicate.add(arr[i]);
            }
        }
        System.out.println("Duplicate IDs : ");

        for(int num : duplicate){
            System.out.println(num + "");
        }
    }
    
}
