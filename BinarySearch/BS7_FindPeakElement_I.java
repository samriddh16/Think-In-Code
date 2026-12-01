// 1st Approach(Brute Force Approach) - Time Complexity - O(n)
// 2nd Approach - Using Binary Search - Time Complexity - O(log(n))
public class BS7_FindPeakElement_I {
    public static int binarySearchForPeakElement(int[] arr, int l, int r, int n) {
        if(l==r){
            return l;
        }
        int mid = (l+r)/2;
        if((mid!=n-1 && arr[mid]>arr[mid+1]) && (mid!=0 && arr[mid]>arr[mid-1]))
            return mid;
        else if(arr[mid]<arr[mid+1])
            return binarySearchForPeakElement(arr, mid+1, r,n);
        else
            return binarySearchForPeakElement(arr, l, mid,n);
    }
    public static void main(String[] args) {
        int[] nums = {3,2,1};
        // 1st Approach
//        int peak=-1,n = nums.length;
//        for(int i=0; i<n; i++){
//            int num = nums[i];
//            if(i==0 && num>nums[i+1]){
//                peak = i;
//                break;
//            }
//            else if(i==n-1 && num>nums[i-1]){
//                peak = i;
//                break;
//            }
//            else if(num>nums[i+1] && num>nums[i-1]){
//                peak = i;
//                break;
//            }
//        }
//        System.out.println(peak);

        // 2nd Approach
        int n = nums.length;
        if(n==1){
            System.out.println(0);
            return;
        }
        int peak = binarySearchForPeakElement(nums, 0, nums.length-1,n);
        System.out.println(peak);
    }
}
