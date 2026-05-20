package dsaproblems.PrefixSum;

public class PrefixSumOfArr {
    public static void main(String[] args) {
        int arr[]={1,7,3,6,5,6};
        int result[]=FindPrefixSum(arr);
        for(int i=0;i<result.length;i++){
            System.out.print(result[i]+" ");
        }
    }
    public static int[] FindPrefixSum(int arr[]){
        int res[]=new int[arr.length];
        res[0]=arr[0];
        for(int i=1; i<arr.length; i++){
            res[i]=res[i-1]+arr[i];
        }
        return res;
    }
}
