package dsaproblems.PrefixSum;

public class SuffixSumOfArr {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int result[]=FindSuffixSum(arr);
        for(int i=0;i<result.length;i++){
            System.out.print(result[i]+" ");
        }
    }
    public static int[] FindSuffixSum(int arr[]){
        int res[]=new int[arr.length];
        res[arr.length-1]=arr[arr.length-1];
        for(int i=arr.length-2; i>=0; i--){
            res[i]=res[i+1]+arr[i];
        }
        return res;
    }
}
