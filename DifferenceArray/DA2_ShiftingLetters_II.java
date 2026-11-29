public class DA2_ShiftingLetters_II {
    public static void main(String[] args) {
        String s = "abc";
        int[][] shifts = {
                {0, 1, 0},
                {1, 2, 1},
                {0, 2, 1}
        };
        StringBuilder shiftedLetters= new StringBuilder();
        int n = s.length();
        int[] res = new int[n];
        for(int[] shift : shifts) {
            int l = shift[0],r = shift[1],i=shift[2];
            if(i==0){
                res[l]-=1;
                if(r+1<n)
                    res[r+1]+=1;
            }else{
                res[l]+=1;
                if(r+1<n)
                    res[r+1]-=1;
            }
        }
        for(int i=1; i<n; i++){
            res[i]+=res[i-1];
        }
        for(int i=0; i<n; i++){
            int mod = res[i]%26;
            if(mod<0)
                mod+=26;
            shiftedLetters.append( (char)((s.charAt(i) - 'a' + mod)%26 + 'a'));
        }
        System.out.println(shiftedLetters);
    }
}
