import java.util.Arrays;

public class DA1_RangeAddition_PREMIUM {
    public static void main(String[] args) {
        int length = 5;
        int[][] updates = {
                {1, 3, 2},
                {2, 4, 3},
                {0, 2, -2}
        };
        int[] res = new int[length];
        for(int[] arr: updates) {
            res[arr[0]] += arr[2];
            if(arr[1]+1<length)
                res[arr[1]+1] -= arr[2];
        }
        for(int i = 1; i < length; i++) {
            res[i]+=res[i-1];
        }
        System.out.println(Arrays.toString(res));
    }
}
