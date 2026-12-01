import java.util.Arrays;

public class BS9_SuccessfulPairsOfSpellsAndPotions {
    // Recursive Approach
//    public static int getCountR(int spell, int[] potions, int l, int r, long success, int count){
//        if(l > r)
//            return count;
//        int mid = (l+r)/2;
//        if((long) potions[mid] *spell>=success){
//            count += r-mid+1;
//            return getCount(spell, potions, l, mid-1, success, count);
//        }else{
//            return getCount(spell, potions, mid+1, r, success, count);
//        }
//    }

    // Iterative Approach ( Faster than recursive one as that involves, call to recursive stacks)
    public static int getCountI(int spell, int[] potions, int l, int r, long success){
        int count = 0;
        while(l <= r){
            int mid = l+((r-l)/2);
            if((long) potions[mid] *spell>=success){
                count += r-mid+1;
                r = mid-1;
            }else{
                l = mid+1;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] spells = {5,1,3};
        int[] potions = {1,2,3,4,5};
        long success = 7;
        Arrays.sort(potions);
        int[] ans = new int[spells.length];
        for (int i = 0; i < spells.length; i++) {
//            count = getCountR(spells[i],potions,0,potions.length-1,success,count);
            int count = getCountI(spells[i], potions, 0,potions.length-1, success);
            ans[i]=count;
        }
        System.out.println(Arrays.toString(ans));
    }
}
