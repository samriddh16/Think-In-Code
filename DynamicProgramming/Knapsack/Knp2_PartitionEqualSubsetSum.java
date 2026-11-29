package Knapsack;

public class Knp2_PartitionEqualSubsetSum {
    public static void main(String[] args) {
        int[] nums = {2,7,11,6};
        int n = nums.length;
        int totalSum=0;
        for(int i:nums)
            totalSum+=i;
        if(totalSum%2==1) {
            System.out.println(false);
            return;
        }
        totalSum=totalSum/2;
        int[] prev = new int[totalSum+1];
        int[] curr = new int[totalSum+1];
        prev[0]= 1; curr[0]=1;
        for(int i=1 ; i<n ; i++){
            for(int j=1 ; j<totalSum+1 ; j++){
                int skip = prev[j];
                int take=0;
                if(nums[i-1]<=j)
                    take = prev[j-nums[i-1]];
                curr[j] = skip | take;
            }
            prev=curr.clone();
        }
        boolean res = curr[totalSum] != 0;
        System.out.println(res);
    }
}
