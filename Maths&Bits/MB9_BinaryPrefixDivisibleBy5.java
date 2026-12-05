import java.util.ArrayList;
import java.util.List;

public class MB9_BinaryPrefixDivisibleBy5 {
    public static void main(String[] args) {
        int[] nums = {1,0,0,1,0,1,0,0,1,0,1,1,1,1,1,1,1,1,1,1,0,0,0,0,1,0,1,0,0,0,0,1,1,0,1,0,0,0,1};
        List<Boolean> result = new ArrayList<>();
        long num=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]==0){
                num = (num*2)%5;
            }else{
                num = (num*2+1)%5;
            }
            if(num==0)
                result.add(true);
            else
                result.add(false);
        }
        System.out.println(result);
    }
}
