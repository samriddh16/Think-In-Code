import java.util.HashMap;
import java.util.Map;

// This is O(n^2) approach and we have derived the logic from this equation which we have used in part 1
// of this problem, so there we have used cum[j]-cum[i-1]>0 , we can convert it like cum[i-1]<cum[j] too
// and then with map we can convert it to O(n).
public class PS2_CountSubarraysWithMajorityElement_II {
    public static void main(String[] args) {
        int[] nums = {1,2,2,3};
        int target =2;
        int n = nums.length;
        long cumSum=0, validSubarray=0, result=0;
        Map<Long,Integer> map = new HashMap<>();
        map.put(0L,1);
        for (int num : nums) {
            if (num == target) {
                validSubarray += map.getOrDefault(cumSum, 0);
                cumSum++;
            } else {
                cumSum--;
                validSubarray -= map.getOrDefault(cumSum, 0);
            }
            map.put(cumSum, map.getOrDefault(cumSum, 0) + 1);
            result += validSubarray;
        }
        System.out.println(result);
    }
}
