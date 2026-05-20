package dsaproblems;

import java.util.HashMap;
import java.util.Map;

public class LongestSubarrayWhichHasAtLeastKthDistinctNum {
    public static void main(String[] args) {
        int arr[]={1,2,1,3,4, 1, 2, 3};
        int k=3;
        System.out.println(longestSubarrayWithAtLeastKthDistinctNum(arr,k));
    }
    // public static int longestSubarrayWithAtLeastKthDistinctNum(int arr[], int k){
    //     Map<Integer, Integer> map = new HashMap<>();
    //     int low=0;
    //     int high=0;
    //     int maxLength=0;
    //     for(high=0; high<arr.length; high++){
    //         map.put(arr[high],map.getOrDefault(arr[high], 0)+1);
    //          // ✅ Only check condition, don't shrink
    //     if(map.size() >= k){
    //         maxLength = Math.max(maxLength, high - low + 1);
    //     }
    //     }
    //     return maxLength;
    // }

    public static int longestSubarrayWithAtLeastKthDistinctNum(int arr[], int k){
        int brr[]=new int[256];
        
        int low=0;
        int maxLength=0;
        for(int high=0; high<arr.length; high++){
            brr[arr[high]]++;
            while(brr.length>=k){
                if(brr[arr[low]]>1){
                    brr[arr[low]]--;
                }
                else if(brr[arr[low]]==0){
                    low++;
                }
                if(brr.length>=k){
                    maxLength = Math.max(maxLength, high - low + 1);
                }
            }
        }
        return maxLength;
    }
}
