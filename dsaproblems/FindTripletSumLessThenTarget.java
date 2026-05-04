package dsaproblems;

import java.util.Arrays;

// Using Two Pointer Approach
// Time Complexity: O(n^2)
// Space Complexity: O(1)
public class FindTripletSumLessThenTarget {
    public static void main(String[] args) {
        int arr[]={-2,0,1,3,2};
        int target=2;
        System.out.println(NumbersOfTripletSumLessThenTarget(arr,target));
    }
    public static int NumbersOfTripletSumLessThenTarget(int arr[], int target){
        int count=0;
        Arrays.sort(arr);
        for(int i=0; i<arr.length-2; i++){
            int start=i+1;
            int end=arr.length-1;
            while(start<end){
                int sum=arr[i]+arr[start]+arr[end];
                if(sum<target){
                    count=count+(end-start); // All triplets between start and end are valid
                    start++;
                }
                else{
                    end--;
                }
            }
        }
        return count;
    }
}
