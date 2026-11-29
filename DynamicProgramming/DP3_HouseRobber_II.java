import java.util.Arrays;

// Here we are using code and logic of House Robber I only, but we have to do this for two cases:-
// i) In which we include the first index, then we cannot include the second index
// ii) In which we exclude the first index, then we can include the second index
// We can easily code tabulation and tabulation with constant space approaches as we have to simply
// copy-paste House Robber_I code.
public class DP3_HouseRobber_II {
    public static int getRob(int[] nums, int[] arr, int idx, int r){
        if(idx > r){
            return 0;
        }
        if(arr[idx]!=-1){
            return arr[idx];
        }
        int select = nums[idx]+getRob(nums,arr,idx+2,r);
        int skip = getRob(nums,arr,idx+1,r);
        return arr[idx] = Math.max(select,skip);
    }

    public static void main(String[] args) {
        int[] nums = {10,1,10,1,10,1};
        int[] arr1 = new int[nums.length];
        int[] arr2 = new int[nums.length];
        Arrays.fill(arr1,-1);
        Arrays.fill(arr2,-1);
        if(nums.length==1){
            System.out.println(nums[0]);
            return;
        }
        if(nums.length==2){
            System.out.println(Math.max(nums[0],nums[1]));
            return;
        }
        int result1 = getRob(nums,arr1,0,nums.length-2);
        int result2 = getRob(nums,arr2,1,nums.length-1);
        System.out.println(Math.max(result1,result2));
    }
}
