import java.util.ArrayList;

class FindClosestPairFromTwoArrays {
    public static ArrayList<Integer> findClosestPair(int arr1[], int arr2[], int x) {
        // code here
        int n = arr1.length;
        int m = arr2.length;
        int i = 0, j = m - 1;
        int diff = Integer.MAX_VALUE;
        ArrayList<Integer> res = new ArrayList<>();
        while (i < n && j >= 0) {
            int sum = arr1[i] + arr2[j];
            if (Math.abs(sum - x) < diff) {
                diff = Math.abs(sum - x);
                res.clear();
                res.add(arr1[i]);
                res.add(arr2[j]);
            }
            if (sum > x) j--;
            else i++;
        }
        return res;
    }
}

public class FCPFTA {
    public static void main(String[] args) {
        FindClosestPairFromTwoArrays fcpfta = new FindClosestPairFromTwoArrays();
        int arr1[] = {1, 4, 5, 7};
        int arr2[] = {10, 20, 30, 40};
        int x = 32;
        ArrayList<Integer> res = fcpfta.findClosestPair(arr1, arr2, x);     
        System.out.println(res);
    }
}
