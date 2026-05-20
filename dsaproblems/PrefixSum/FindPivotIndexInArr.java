package dsaproblems.PrefixSum;


// We can also find this by using prefix sum and suffix sum array but that will take O(n) space and O(n) time complexity
// But the below approach will take O(n) time complexity and O(1) space complexity

public class FindPivotIndexInArr {
    public static void main(String[] args) {
        int arr[]={1,7,3,6,5,6};
        int result=FindPivotIndex(arr);
        System.out.println(result);
    }
    public static int FindPivotIndex(int arr[]){
        int totalSum=0;
        for(int i=0;i<arr.length;i++){
            totalSum+=arr[i];
        }
        int leftSum=0;
        for(int i=0;i<arr.length;i++){
            int rightSum=totalSum-leftSum-arr[i];
            if(leftSum==rightSum){
                return i;
            }
            leftSum+=arr[i];
        }
        return -1;
    }
}
