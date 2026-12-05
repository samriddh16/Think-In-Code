// This is a O(n^2) approach and there can be some other O(n^2) approaches too such as, we first
// calculate a cumulative sum of the array with modifications and then use cum[j]-cum[i-1]>0. And the
// O(n) approach for part II of this problem is inspired from this.
public class PS1_CountSubarraysWithMajorityElement_I {
    public static void main(String[] args) {
        int[] nums = {1,1,1,1};
        int target =1;
        int n = nums.length;
        int count=0, result=0;
        for(int i=0 ; i<n ; i++){
            count=0;
            for(int j=i ; j<n ; j++){
                if(nums[j]==target)
                    count++;
                else
                    count--;

                if(count>0)
                    result++;
            }
        }
        System.out.println(result);
    }
}
