package dsaproblems.KadanesAlg;

public class MaxSumSubarr {
    public static void main(String[] args) {
        int arr[]={-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(maxSumSubarr(arr));
    }
    public static int maxSumSubarr(int arr[]){
        int bestEnding=arr[0];
        int res=arr[0];
        if(arr.length==1){
            return arr[0];
        }
        for(int i=1; i<arr.length; i++){
            bestEnding=Math.max(arr[i], bestEnding+arr[i]);
            res=Math.max(res, bestEnding);
        }
        return res;
    }
}
