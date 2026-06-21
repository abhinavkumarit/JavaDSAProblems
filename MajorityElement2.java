import java.util.ArrayList;

public class MajorityElement2 {
    public static void main(String[] args) {
        int arr[]={2, 2, 3, 1, 3, 2, 1, 1};
        ArrayList<Integer> result=MajorityElement(arr);
        System.out.println(result);
    }
    public static ArrayList<Integer> MajorityElement(int arr[]){
          ArrayList<Integer> result = new ArrayList<>();

        int candidate1 = -1;
        int candidate2 = -1;

        int count1 = 0;
        int count2 = 0;

        for (int elem : arr) {

            if (elem == candidate1) {
                count1++;
            }
            else if (elem == candidate2) {
                count2++;
            }
            else if (count1 == 0) {
                candidate1 = elem;
                count1 = 1;
            }
            else if (count2 == 0) {
                candidate2 = elem;
                count2 = 1;
            }
            else {
                count1--;
                count2--;
            }
        }

        // Verification Pass
        count1 = 0;
        count2 = 0;

        for (int elem : arr) {
            if (elem == candidate1) {
                count1++;
            }
            else if (elem == candidate2) {
                count2++;
            }
        }

        int n = arr.length;

        if (count1 > n / 3) {
            result.add(candidate1);
        }

        if (count2 > n / 3) {
            result.add(candidate2);
        }

        return result;
    }
}