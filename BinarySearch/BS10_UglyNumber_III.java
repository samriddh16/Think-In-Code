// This is a nice binary search on answer and maths problem. The mathematical concept used here to find the
// count of ugly numbers till N is principle of inclusion & exclusion.
public class BS10_UglyNumber_III {
    private static long ab, bc, ac, abc;
    public static void main(String[] args) {
        int n = 5, a = 2, b = 11, c = 13;
        ab = lcm(a, b);
        bc = lcm(b, c);
        ac = lcm(a, c);
        abc = lcm(ab, c);

        long l = 1, r = 2_000_000_000L, result = r;

        while (l <= r) {
            long mid = l + (r - l) / 2;

            if (count(mid, a, b, c) >= n) {
                result = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        System.out.println(result);
    }

    private static long count(long x, long a, long b, long c) {
        long cnt = x / a + x / b + x / c;
        cnt -= x / ab;
        cnt -= x / bc;
        cnt -= x / ac;
        cnt += x / abc;
        return cnt;
    }

    private static long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    private static long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}
