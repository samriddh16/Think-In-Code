public class MB10_SmallestIntegerDivisibleByK {
    public static void main(String[] args) {
        int k=19;
        // Approach 1
//        int num=1%k,count=1;
//        if(k%2==0 || k%5==0)
//            System.out.println(-1);
//
//        while(num!=0){
//            count++;
//            num=(num*10+1)%k;
//        }
//        System.out.println(count);

        // Approach 2
        int num=0, count=0;
        for(int i=1;i<=k;i++){
            num=(num*10+1)%k;
            if(num==0){
                System.out.println(i);
                return;
            }
        }
        System.out.println(-1);
    }
}
