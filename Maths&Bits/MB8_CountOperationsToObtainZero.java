// Approach 1- This is a brute force approach and it takes
public class MB8_CountOperationsToObtainZero {
    public static void main(String[] args) {
        int num1=4,num2=4;
        int count=0;

        // Approach 1
//        while(num1!=0 && num2!=0){
//            if(num1>=num2)
//                num1 = num1-num2;
//            else
//                num2 = num2-num1;
//            count++;
//        }
//        System.out.println(count);

        // Approach2
        while(num1>0 && num2>0){
            count+= num1/num2;
            num1 = num1%num2;
            int temp=num1;
            num1=num2;
            num2=temp;
        }
        System.out.println(count);
    }
}
