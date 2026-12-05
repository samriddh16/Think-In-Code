public class MB7_SmallestNumWithAllSetBits {
    public static void main(String[] args) {
        int n=10;

        // 1st Approach
//        int num=1;
//        while(num<n){
//            num=num*2+1;
//        }
//        System.out.println(n);

        // 2nd Approach
        int bits = (int)(Math.log(n)/Math.log(2))+1;
        int num = (1<<bits)-1;
        System.out.println(num);
    }
}
