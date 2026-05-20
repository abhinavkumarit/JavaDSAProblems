package dsaproblems;
import java.util.*;
public class LongestSubstringWithKthDistinctChar {
    // As this sliding window approach of variable size, we will be using HashMap to store the count of characters in the current window
    public static void main(String[] args) {
        String s = "eceba";
        int k = 2;
        System.out.println(lengthOfLongestSubstringKDistinct(s, k));
    }
    public static int lengthOfLongestSubstringKDistinct(String s, int k) {
        // Implementation for finding the longest substring with k distinct characters
        Map<Character, Integer> map = new HashMap<>();
        char arr[]=s.toCharArray();
        int low=0;
        int high=0;
        int maxLength=0;
        while(high<arr.length){
            map.put(arr[high], map.getOrDefault(arr[high], 0)+1);
            while(map.size()>k){
                if(map.get(arr[low])>1){
                    map.put(arr[low], map.get(arr[low])-1);
                }
                else{
                    map.remove(arr[low]);
                    low++;
                }
            }
            maxLength=Math.max(maxLength, high-low+1);
            high++;
        }
        return maxLength;
    }
    
}
