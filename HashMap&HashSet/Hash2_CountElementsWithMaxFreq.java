import java.util.HashMap;
import java.util.Set;

// 1st Approach - It is a 2 pass solution. Time Complexity - O(2*n)
// 2nd Approach - It is a 1 pass solution. Time Complexity - O(n)
public class Hash2_CountElementsWithMaxFreq {
    public static void main(String[] args) {
        int[] nums = {1,5,2,3,4,5,6,6,3};
        // 1st Approach - 2 Pass Solution
//        HashMap<Integer,Integer> hm = new HashMap<>();
//        int maxCount = Integer.MIN_VALUE, totalCount = 0;
//        for(int i=0;i<nums.length;i++){
//            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
//        }
//        Set<Integer> set = hm.keySet();
//        for(Integer i : set){
//            if(hm.get(i)>maxCount){
//                maxCount = hm.get(i);
//                totalCount = 0;
//            }
//            if(hm.get(i)==maxCount){
//                totalCount+=maxCount;
//            }
//        }
//        System.out.println(totalCount);

        // 2nd Approach
        int[] freq = new int[101];
        int maxFreq = Integer.MIN_VALUE,countOfMax = 0;
        for (int i = 0; i < nums.length; i++) {
            freq[nums[i]]++;
            if (freq[nums[i]] > maxFreq) {
                maxFreq = freq[nums[i]];
                countOfMax=0;
            }
            if(freq[nums[i]] == maxFreq){
                countOfMax++;
            }
        }
        System.out.println(countOfMax*maxFreq);
    }
}
