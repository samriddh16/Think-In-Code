public class DP21_SubsequenceAfterOneReplacement {
    public static void main(String[] args) {
        String s = "plane";
        String t = "apple";
        if(s.length()>t.length()) {
            System.out.println(false);
            return;
        }
        boolean res = solve(0, 0, s, t, 1) != 0;
        System.out.println(res);

    }

    public static int solve(int i, int j,String s, String t, int k) {
        if(i>s.length())
            return 1;
        int use=0, notUse=0;
        if(s.charAt(i) == t.charAt(j))
            return solve(i+1,j+1,s,t,k);
        else{
            if(k==0)
                return 0;
            use = solve(i+1,j+1,s,t,k-1);
            notUse = solve(i,j+1,s,t,k);
        }
        return use|notUse;
    }
}
