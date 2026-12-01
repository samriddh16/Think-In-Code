public class MB3_AddBinary {
    public static void main(String[] args) {
        String a = "11111";
        String b = "101";
        StringBuilder result = new StringBuilder();
        int n = a.length();
        int m = b.length();
        int i=n-1, j=m-1,carry=0;
        while(i>=0 && j>=0){
            int c = ((a.charAt(i)-'0') ^ (b.charAt(j)-'0')) ^ carry;
            int d = (a.charAt(i)-'0')+(b.charAt(j)-'0')+carry;
            result.append(c);
            if(d==2 || d==3){
                carry=1;
            }else
                carry=0;
            i--;
            j--;
        }
        while(i>=0){
            int c = ((a.charAt(i)-'0')) ^ carry;
            int d = (a.charAt(i)-'0')+carry;
            result.append(c);
            if(d==2 || d==3){
                carry=1;
            }else
                carry=0;
            i--;
        }
        while(j>=0){
            int c = ((b.charAt(j)-'0')) ^ carry;
            int d = (b.charAt(j)-'0')+carry;
            result.append(c);
            if(d==2 || d==3){
                carry=1;
            }else
                carry=0;
            j--;
        }
        if(carry==1)
            result.append(1);
        System.out.println(result.reverse());
    }
}
