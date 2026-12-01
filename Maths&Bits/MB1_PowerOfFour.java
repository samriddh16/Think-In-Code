public class MB1_PowerOfFour {
    public static void main(String[] args) {
        int n = 48;
        boolean isPowerOfFour = false;
        // 1st Approach
//        while(n%4==0){
//            n/=4;
//        }
//        if(n==1)
//            isPowerOfFour = true;
//        System.out.println(isPowerOfFour);

        // 2nd Approach
//        int x = (int) (Math.log(n)/Math.log(4));
//        if(1<<(2*x)==n)
//            isPowerOfFour = true;
//        System.out.println(isPowerOfFour);

        // 3rd Approach(Best One)
        if((n&(n-1))==0 && (n-1)%3==0)
            isPowerOfFour = true;
        System.out.println(isPowerOfFour);
    }
}
