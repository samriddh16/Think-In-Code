public class DA4_ZeroArrayTransformation_I {
    public static void main(String[] args) {
        int[] nums = {4, 3, 2, 1};
        int[][] queries = {
                {1, 3},
                {0, 2}
        };
        int n = nums.length;
        int[] calc = new int[n + 1];

        for (int[] arr : queries) {
            int l = arr[0];
            int r = arr[1];

            calc[l] += 1;
            if (r + 1 < n) {
                calc[r + 1] -= 1;
            }
        }

        for (int i = 1; i < n; i++) {
            calc[i] += calc[i - 1];
        }

        for (int i = 0; i < n; i++) {
            if (calc[i] < nums[i]) {
                System.out.println(false);
                return;
            }
        }
        System.out.println(true);
    }
}
