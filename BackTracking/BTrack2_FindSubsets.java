import java.util.*;

// Remember there is another simple approach to remove this duplicate rather using help of Set which I
// have to learn.
public class BTrack2_FindSubsets {
    public static void findSubsets(List<Integer> arr, List<Integer> subset, Set<List<Integer>> lists, int i) {
        if(i==arr.size()){
            lists.add(new ArrayList<>(subset));
            return;
        }
        findSubsets(arr,subset,lists,i+1);
        subset.add(arr.get(i));
        findSubsets(arr,subset,lists, i+1);
        subset.removeLast();
    }
    public static void main(String[] args) {
        int[] nums = {4,4,4,1,4};
        Arrays.sort(nums);
        List<Integer> list = Arrays.stream(nums).boxed().toList();
        Set<List<Integer>> llist = new HashSet<>();
        findSubsets(list, new ArrayList<>(), llist, 0);
        System.out.println(llist);
    }
}
