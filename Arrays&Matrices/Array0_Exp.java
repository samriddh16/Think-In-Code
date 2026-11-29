import java.util.Arrays;

public class Array0_Exp {
    public static void main(String[] args) {
        int[][] ar= {{1,2,3},{4,5},{7,8,9}};
        for(int[] arr : ar){
            for(int num : arr){
                System.out.print(num+" ");
            }
            System.out.println();
        }
//        Arrays.sort(ar);
        System.out.println(ar.length);
    }
}
