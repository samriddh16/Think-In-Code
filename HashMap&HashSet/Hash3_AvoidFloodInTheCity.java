import java.util.*;

public class Hash3_AvoidFloodInTheCity {
    public static void main(String[] args) {
        int[] rains = {0,0,1,2,0,1,0,2};
        TreeSet<Integer> set = new TreeSet<>();
        Map<Integer, Integer> map = new HashMap<>();
        int[] ans = new int[rains.length];
        for (int i = 0; i < rains.length; i++) {
            if(rains[i] == 0) {
                set.add(i);
            }
            else if(!map.containsKey(rains[i])) {
                map.put(rains[i],i);
                ans[i] = -1;
            }else{
                Integer idx = set.higher(map.get(rains[i]));
                if(idx==null){
                    System.out.println("Empty Array");
                    return;
                }
                ans[i] = -1;
                ans[idx] = rains[i];
                map.put(rains[i],i);
                set.remove(idx);
            }
        }
        for (int i = 0; i < ans.length; i++) {
            if (rains[i] == 0 && ans[i] == 0) {
                ans[i] = 1;
            }
        }
        System.out.println(Arrays.toString(ans));
    }
}
