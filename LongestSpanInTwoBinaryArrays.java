import java.util.*;

class Solution {
    public int equalSumSpan(int[] a1, int[] a2) {
        int n = a1.length;
        
        HashMap<Integer, Integer> map = new HashMap<>();
        
        int prefixDiff = 0;
        int maxLen = 0;
        
        for (int i = 0; i < n; i++) {
            prefixDiff += (a1[i] - a2[i]);
            if (prefixDiff == 0) {
                maxLen = i + 1;
            }
            
            if (map.containsKey(prefixDiff)) {
                maxLen = Math.max(maxLen, i - map.get(prefixDiff));
            } else {
                map.put(prefixDiff, i);
            }
        }
        
        return maxLen;
    }
}

public class LongestSpanInTwoBinaryArrays {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s);
    }
}