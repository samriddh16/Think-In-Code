// Brute Force - TC - O(n*log(n)) , SC - O(1)
// DP + Memo - TC - o(n*log(n)) , SC - o(n)
public class DP9_RotatedDigits {
    static int[] t;
    public static void main(String[] args) {
        int n = 857;

        // Brute Force Approach
        int count = 0;

        for (int i = 1; i <= n; i++) {
            if (isGood(i)) {
                count++;
            }
        }
        System.out.println(count);
        
        // DP + Memoization Approach
        t = new int[n + 1];
        java.util.Arrays.fill(t, -1);

        int count1 = 0;

        // 0 = same, 1 = good, 2 = invalid
        for (int i = 1; i <= n; i++) {
            if (solve(i) == 1) {
                count1++;
            }
        }

        System.out.println(count1);
    }

    private static boolean isGood(int num) {
        boolean changed = false;

        while (num > 0) {
            int digit = num % 10;

            if (digit == 3 || digit == 4 || digit == 7) return false;
            if (digit == 2 || digit == 5 || digit == 6 || digit == 9) changed = true;

            num /= 10;
        }
        return changed;
    }

    private static int solve(int num) {
        if (t[num] != -1)
            return t[num];

        if (num == 0)
            return t[num] = 0;

        int remain = solve(num / 10);
        if (remain == 2)
            return t[num] = 2;

        int d = num % 10;
        int digitCheck;

        if (d == 0 || d == 1 || d == 8)
            digitCheck = 0;   // same
        else if (d == 2 || d == 5 || d == 6 || d == 9)
            digitCheck = 1;   // good
        else
            return t[num] = 2; // invalid

        if (remain == 0 && digitCheck == 0)
            return t[num] = 0;

        return t[num] = 1;
    }
}
