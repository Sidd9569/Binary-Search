// Q1. Given a sorted array of n elements and a target ‘x’. Find the last occurrence of ‘x’ in the array. If ‘x’ does
// not exist return -1.
public class Assignment1{
    public static void main(String [] args){
        int [] arr = {1,2,3,3,4,4,4,5};
        int n = arr.length;
        int target = 6;
        int low = 0 ;
        int high  = n-1;
        int ans = -1;
        while(low<=high){
            int mid = low + (high - low)/2;
            if(arr[mid]==target){
                ans = mid ;
                low = mid + 1;
            }
            else if(arr[mid]<target){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        
        System.out.println(ans);
    }
}