package dsaproblems;

// Using Three Pointer Approach
// Time Complexity: O(n)
// Space Complexity: O(1)


public class DutchNationalFlag {
    public static void main(String[] args) {
        int arr[]={0,1,2,0,1,2};
       int result[]=FindDutchFlag(arr);
       for(int i=0;i<result.length;i++){
           System.out.print(result[i]+" ");
       }
    }
    public static int[] FindDutchFlag(int arr[]){
        int right=arr.length-1;
        int left=0;
        int mid=0;
        while(mid<=right){
            if(arr[mid]==0){
                int temp=arr[left];
                arr[left]=arr[mid];
                arr[mid]=temp;
                mid++;
                left++;
            }
            else if(arr[mid]==1){
                mid++;
            }
            else{
                int temp=arr[right];
                arr[right]=arr[mid];
                arr[mid]=temp;
                right--;
            }
        }
        return arr;
    }
}
