package dsaproblems;


// Given in the array there are some negative and positive numbers, we have to return the square of the numbers in sorted order.
// We have used 2 Pointer approach allong with the Merge two array 

import java.util.*;
public class SquareOfSortedArray {
    public static void main(String[] args) {
        int[] nums = {-4, -1, 0, 3, 10};
        List<Integer>Result=sortedSquares(nums); 
        for (Integer integer : Result) {
            System.out.print(integer + " ");
        }    
    }

    public static List<Integer> sortedSquares(int arr[]){
        List<Integer> result = new ArrayList<>();
        List<Integer>pos=new ArrayList<>();
        List<Integer>neg=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                neg.add(arr[i]*arr[i]);
            }else{
                pos.add(arr[i]*arr[i]);
            }
        }
        if(neg.size()==0){
            for(int i=0;i<arr.length;i++){
                result.add(pos.get(i));
            }
            return result;
        }
        else if(pos.size()==0){
            for(int i=0;i<arr.length;i++){
                result.add(neg.get(i));
            }
            Collections.reverse(result);
            return result;
        }
        else{
            Collections.reverse(neg);
            int i=0;
            int j=0;
            while(i<neg.size() && j<pos.size()){
                if(neg.get(i)<pos.get(j)){
                    result.add(neg.get(i));
                    i++;
                }else{
                    result.add(pos.get(j));
                    j++;
                }
            }
            while(i<neg.size()){
                result.add(neg.get(i));
                i++;
            }
            while(j<pos.size()){
                result.add(pos.get(j));
                j++;
            }
        }
        return result;
    }
}
