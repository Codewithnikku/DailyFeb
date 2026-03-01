import java.util.*;

class Solution {
    public int minOperations(String s, int k) {
        int n = s.length();
        int initialZeros = 0;
        for (char c : s.toCharArray()) {
            if (c == '0') initialZeros++;
        }

        if (initialZeros == 0) return 0;

        int[] dist = new int[n + 1];
        Arrays.fill(dist, -1);
        dist[initialZeros] = 0;

        Queue<Integer> q = new LinkedList<>();
        q.offer(initialZeros);

        TreeSet<Integer> evenSet = new TreeSet<>();
        TreeSet<Integer> oddSet = new TreeSet<>();

        for (int i = 0; i <= n; i++) {
            if (i == initialZeros) continue;
            if (i % 2 == 0) evenSet.add(i);
            else oddSet.add(i);
        }

        while (!q.isEmpty()) {
            int z = q.poll();
            if (z == 0) return dist[0];

            int minZ = Math.abs(z - k);
            int maxZ = Math.min(z + k, 2 * n - z - k);
            
            int targetParity = (z + k) % 2;
            TreeSet<Integer> targetSet = (targetParity == 0) ? evenSet : oddSet;

            Integer next = targetSet.ceiling(minZ);
            while (next != null && next <= maxZ) {
                dist[next] = dist[z] + 1;
                if (next == 0) return dist[next];
                q.offer(next);
                targetSet.remove(next);
                next = targetSet.ceiling(minZ);
            }
        }

        return dist[0];
    }
}

public class MinimumOperationsToEqualizeBinaryString {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "10110";
        int k = 2;
        int ans = solution.minOperations(s, k);
        System.out.println(ans);
    }
}