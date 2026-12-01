public class MB4_FastExponentiation {
    public static double fastExpo(double n, long p) {
        if(p==0)
            return 1.0;
        double num = fastExpo(n,p/2);
        if(p%2==0)
            return num*num;
        return num*num*n;
    }
    public static void main(String[] args) {
        double n=3;
        long p=10;
        if(p>0){
            double result=fastExpo(n,p);
            System.out.println(result);
            return;
        }
        double result=fastExpo(n,(-p));
        System.out.println(1/result);
    }
}
