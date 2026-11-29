import java.util.Arrays;

// Here for each index we have to choose whether we will take it or not. So based on this choice there
// will be different cases.
// For tabulation approach we have to define state of arr[i], so arr[i] will represent maxStolen till
// ith house.
public class DP2_HouseRobber_I {
    // Memoization Approach
    public static int getRob(int[] nums, int[] arr, int idx){
        if(idx >= nums.length){
            return 0;
        }
        if(arr[idx]!=-1){
            return arr[idx];
        }
        int select = nums[idx]+getRob(nums,arr,idx+2);
        int skip = getRob(nums,arr,idx+1);
        return arr[idx] = Math.max(select,skip);
    }
    public static void main(String[] args) {
//        int[] nums = {10,0,0,0,10};
//        int[] arr = new int[nums.length];
//        Arrays.fill(arr,-1);
//        int result = getRob(nums,arr,0);
//        System.out.println(result);

        // Tabulation Approach
//        int[] nums = {2,7,9,3,1};
//        int n=nums.length;
//        if(n==1){
//            System.out.println(nums[0]);
//            return;
//        }
//        int[] arr = new int[n+1];
//        arr[0] = 0;
//        arr[1] = nums[0];
//        for(int i=2;i<=nums.length;i++){
//            int steal = nums[i-1]+arr[i-2];
//            int skip = arr[i-1];
//            arr[i] = Math.max(steal,skip);
//        }
//        System.out.println(arr[n]);

        // Tabulation Approach with constant space
        int[] nums = {2,7,9,3,1};
        int n=nums.length;
        if(n==1){
            System.out.println(nums[0]);
            return;
        }
        int a = 0;
        int b = nums[0];
        int c=0;
        for(int i=2;i<=nums.length;i++){
            int steal = nums[i-1]+a;
            int skip = b;
            c = Math.max(steal,skip);
            a=b;
            b=c;
        }
        System.out.println(c);
    }
}
