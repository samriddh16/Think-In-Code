import java.util.Arrays;
import java.util.HashMap;

// 1st Approach - Time Complexity - O(n), Space Complexity - O(n)
// 2nd Approach - Time Complexity -
public class MB6_TwoSneakyNumofDigitville {
    public static void main(String[] args) {
        // 1st Approach (Simpler One)
        int[] nums = {1,3,0,2,3,1};
//        int[] result = new int[2];
//        int k=0;
//        HashMap<Integer, Integer> map = new HashMap<>();
//        for (int i = 0; i < nums.length; i++) {
//            if (map.containsKey(nums[i])) {
//                result[k++] = nums[i];
//            }else{
//                map.put(nums[i], 1);
//            }
//        }
//        System.out.println(Arrays.toString(result));

        // 2nd Approach (Fantastic Approach using bit masking and manipulation, very useful in other questions also)
        int xor=0, bits=0, n1=0, n2=0, n=nums.length-2;
        for(int i=0;i<nums.length;i++){
            xor^=nums[i];
        }
        for(int i=0 ; i<n ; i++){
            xor^=i;
        }
        while((xor&1)!=1){               // Here we can use a trick -> bitMask = xor & -xor;
            bits++;
            xor=xor>>1;
        }
        int bitMask = 1<<bits;
        System.out.println(bitMask);
        for(int i=0;i<nums.length;i++){
            if((bitMask&nums[i])!=0)      // Here the condition should be !=0 and not ==1 remember.
                n1^=nums[i];
            else
                n2^=nums[i];
        }
        for(int i=0 ; i<n ; i++){
            if((bitMask&i)!=0)
                n1^=i;
            else
                n2^=i;
        }
        System.out.println(n1+" "+n2);
    }
}
