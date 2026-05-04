package dsaproblems;

import java.util.Arrays;
// In this problem we have to find the sum of two numbers which is near to target or equal to target. 
// We can use two pointer approach for this problem.
//  We will sort the array and then we will use two pointers, one at the beginning of the array and one at the end of the array. 
// We will calculate the sum of the two numbers and then we will calculate the difference between the sum and the target. 
// If the difference is less than the minimum difference we have found so far, we will update the minimum difference and the result. 
// If the sum is equal to the target, we will return the sum. If the sum is less than the target, we will move the low pointer to the right.
//  If the sum is greater than the target, we will move the high pointer to the left. 
// We will continue this process until low is less than high.
public class TwoSumProblemNearToTargetOrTarget {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int target = 10;
        int result = NearToAndEqualToTarget(arr, target);
        System.out.println("Result: " + result);
    }
    public static int NearToAndEqualToTarget(int arr[], int target){
        int low=0;
        int high = arr.length-1;
        int sum = 0;
        Arrays.sort(arr);
        int MinDiff = Integer.MAX_VALUE;
        int result = 0;
        while(low<high){
            sum=arr[low]+arr[high];
            int diff = Math.abs(sum-target);
            if(diff<MinDiff){
                MinDiff = diff;
                result = sum;
            }
            if(sum==target){
                result = sum;
                break;  
            }
            else if(sum<target){
                
                low++;
            }
            else if(sum>target){
                high--;
            }
        }
        return result;
    }
}
