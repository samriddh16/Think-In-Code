// Remember-
// 1) Ceiling of n/2 = (n+1)/2
// 2) Floor of n/2 = n/2;
public class MB2_AliceAndBobPlayingFlowerGame {
    public static void main(String[] args) {
        int m=5,n=6;
        int sum1 = ((m+1)/2) * (n/2);
        int sum2 = (m/2) * ((n+1)/2);
        int result = sum1 + sum2;
        System.out.println(result);
    }
}
