package dsaproblems.KadanesAlg;

public class MinSumSubarr {
    public static void main(String[] args) {
        int arr[]={-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(minSumSubarr(arr));
    }

    public static int minSumSubarr(int arr[]){
        int bestEnding=arr[0];
        int res=arr[0];
        if(arr.length==1){
            return arr[0];
        }   
        for(int i=1; i<arr.length; i++){
            bestEnding=Math.min(bestEnding+arr[i],arr[i]);
            res=Math.min(res, bestEnding);

        }
        return res;
    }
}
