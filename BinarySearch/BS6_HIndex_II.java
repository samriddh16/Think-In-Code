public class BS6_HIndex_II {
    public static int getHIndex(int[] arr, int n, int l, int r, int maxH) {
        if(l>r)
            return maxH;
        int mid = (l+r)/2;
        if(arr[mid]>=n-mid){
            maxH = Math.max(maxH, n-mid);
            return getHIndex(arr,n, l, mid-1, maxH);
        }else{
            return getHIndex(arr,n, mid+1, r, maxH);
        }
    }
    public static void main(String[] args) {
        int[] citations = {0,1,1,1,1,1};
        int maxH = 0, n = citations.length;
        int result = getHIndex(citations, n, 0, citations.length - 1,maxH);
        System.out.println(result);
    }
}
