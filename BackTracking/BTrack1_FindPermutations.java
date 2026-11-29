import java.util.*;

// Remember some important points which have been given below in case of Lists because in case of Strings the code
// will be a bit different because there we do not need to write any remove element line after recursive function call
// By using functionality of sets we can also find results in case of duplicate elements in array,
public class BTrack1_FindPermutations {
    public static List<Integer> findList(List<Integer> list , int i) {
        List<Integer> temp = new ArrayList<>();
        for(int j = 0; j < list.size(); j++){
            if(j!=i){
                temp.add(list.get(j));
            }
        }
        return temp;
    }
    public static void findPermutations(List<Integer> arr, List<Integer> perm, Set<List<Integer>> permutations) {
        if(arr.isEmpty()){
            // Remember here we need to add a copy because if we do not then change in list will also change the list
            // added to the permutations.
            permutations.add(new ArrayList<>(perm));
            return;
        }

        for(int i=0; i<arr.size(); i++) {
            int num = arr.get(i);
            List<Integer> newList = findList(arr, i);
            perm.add(num);
            findPermutations(newList, perm , permutations);
            // This step also need to be done as list are pass by reference type
            perm.removeLast();
        }
    }
    public static void main(String[] args) {
        int[] nums = {1,1,2};
        List<Integer> list = Arrays.stream(nums).boxed().toList();
        Set<List<Integer>> result = new HashSet<>();
        findPermutations(list, new ArrayList<>(), result);
        System.out.println(result);
    }
}
