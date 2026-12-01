// Wrong
public class MB5_CalcMoneyInLeetcodeBank {
    public static void main(String[] args) {
        int n = 100;
        int l = n/7;
        int m = n%7;
        int result=0;
        for(int i=0 ; i<l ; i++){
            if(i==0)
                result=28;
            else
                result = result+(result-i+(7+i));
        }
        for(int i=0 ; i<m ; i++){
            result = result+(l+i+1);
        }
        System.out.println(result);
    }
}
