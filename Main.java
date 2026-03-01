import java.util.*;

class CountSubarraysWithXOR {
    public long subarrayXor(int arr[], int k) {
        long count = 0;
        int prefixXor = 0;
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        freqMap.put(0, 1);

        for (int num : arr) {
            prefixXor ^= num;

            int requiredXor = prefixXor ^ k;
            count += freqMap.getOrDefault(requiredXor, 0);

            freqMap.put(prefixXor, freqMap.getOrDefault(prefixXor, 0) + 1);
        }

        return count;
    }
}

public class Main {
    public static void main(String[] args) {
        CountSubarraysWithXOR obj = new CountSubarraysWithXOR();
        int[] arr = {4, 2, 2, 4};
        int k = 6;
        System.out.println(obj.subarrayXor(arr, k));
    }
}