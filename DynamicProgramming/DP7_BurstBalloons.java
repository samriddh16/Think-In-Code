import java.util.Arrays;

public class DP7_BurstBalloons {
    public static int getMaxCoins(int[] nums, int[][] ballons, int l, int r){
        if(l>r) return 0;
        if(ballons[l][r]!=-1) return ballons[l][r];
        int maxC = Integer.MIN_VALUE;
        for(int i=l; i<=r; i++){
            int cost = nums[l-1]*nums[i]*nums[r+1]
                    +getMaxCoins(nums,ballons, l,i-1)+getMaxCoins(nums,ballons,i+1,r);
            maxC = Math.max(maxC,cost);
        }
        return ballons[l][r]=maxC;
    }
    public static void main(String[] args) {
        int[] nums = {1,5};
        int n=nums.length;
        int[] arr = new int[n + 2];
        arr[0] = arr[n + 1] = 1;
        for (int i = 0; i < n; i++) arr[i + 1] = nums[i];
        int m=arr.length;
        int[][] ballons = new int[m][m];
        for (int[] row : ballons) Arrays.fill(row, -1);
        int maxCoins = getMaxCoins(arr, ballons,1, n);
        System.out.println(maxCoins);
    }
}
