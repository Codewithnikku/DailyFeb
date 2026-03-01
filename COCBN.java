class ConcatinationOfConsecutiveBinaryNumbers {
    public int concatenatedBinary(int n) {
        long res = 0;
        for (int i = 1; i <= n; i++) {
            res = ((res << Integer.toBinaryString(i).length()) + i) % 1000000007;
        }
        return (int) res;
    }
}

public class COCBN {
    public static void main(String[] args) {
        ConcatinationOfConsecutiveBinaryNumbers cocbn = new ConcatinationOfConsecutiveBinaryNumbers();
        System.out.println(cocbn.concatenatedBinary(3));
    }
}