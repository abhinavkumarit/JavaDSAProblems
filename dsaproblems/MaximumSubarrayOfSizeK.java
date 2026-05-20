package dsaproblems;

public class MaximumSubarrayOfSizeK {
    public static void main(String[] args) {
        int arr[]={6,2,4,5,6,1,3,2,7};
        int k=3;
        System.out.println(maximumSubarrayOfSizeK(arr,k));
    }
    public static int maximumSubarrayOfSizeK(int arr[], int k){
         int low=0;
        int high=0;
        int maxSum=0;
        int sum=0;
        for(high=0; high<k; high++){
            sum+=arr[high];
        }
        maxSum=maxSum>sum ? maxSum : sum;
        while(high<arr.length){
            sum=sum+(arr[high]-arr[low]);
            maxSum=maxSum>sum ? maxSum : sum;
            high++;
            low++;
            
        }
        return maxSum;

    }
}
