package dsaproblems;
// Using Two Pointer Approach
import java.util.*;
public class TripleSumEqualToZero {


    public static List<List<Integer>> TripleSumProblem(int arr[]){
        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(arr);

        for (int i = 0; i < arr.length - 2; i++) {

            // Skip duplicate values for i
            if (i > 0 && arr[i] == arr[i - 1]) continue;

            int low = i + 1;
            int high = arr.length - 1;

            while (low < high) {
                int sum = arr[i] + arr[low] + arr[high];

                if (sum == 0) {
                    result.add(Arrays.asList(arr[i], arr[low], arr[high]));

                    // Skip duplicates for low
                    while (low < high && arr[low] == arr[low + 1]) low++;

                    // Skip duplicates for high
                    while (low < high && arr[high] == arr[high - 1]) high--;

                    low++;
                    high--;
                }
                else if (sum < 0) {
                    low++;  // increase sum
                }
                else {
                    high--; // decrease sum
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int arr[] = {0, -1, 2, -3, 1};
        System.out.println(TripleSumProblem(arr));


    }
}
