// Important points -
// 1) Remember we need to loop through all 32 bits and not until num becomes zero.
// 2) Also result<<1 line should not be at last as it will change the result.
public class MB11_ReverseBits {
    public static void main(String[] args) {
        int num = 43261596;
        int result=0;
        for(int i=0 ; i<32 ; i++){
            int b = num & 1;
            result=result<<1;
            result= result|b;
            num = num >> 1;
        }
        System.out.println(result);
    }
}
