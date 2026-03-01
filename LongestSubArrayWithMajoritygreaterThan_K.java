import java.util.*;

class Solution {
    public int longestSubarray(int[] arr, int k) {
        int prefix = 0;
        int maxLen = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > k)
                prefix += 1;
            else
                prefix -= 1;

            if (prefix > 0) {
                maxLen = i + 1;
            } else if (map.containsKey(prefix - 1)) {
                maxLen = Math.max(maxLen, i - map.get(prefix - 1));
            }

            if (!map.containsKey(prefix)) {
                map.put(prefix, i);
            }
        }
        return maxLen;
    }
}

public class LongestSubArrayWithMajoritygreaterThan_K {
    public static void main(String[] args) {
        Solution s = new Solution();

        int[] arr = { 1, 2, 3, 4, 5 };
        int k = 2;

        int result = s.longestSubarray(arr, k);
        System.out.println(result);
    }
}