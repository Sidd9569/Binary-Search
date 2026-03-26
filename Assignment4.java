// Q4. Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n]
// inclusive in sorted order.There is only one repeated number in nums, return this repeated number.

public class Assignment4{
    public static void main(String [] args){
        int [] arr = {1,2,2,3,4,5};
        int n = arr.length;
        int ans = -1;
        int low = 1 ; 
        int high = n-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            int count = 0 ;
            for(int i = 0 ; i < n ;i++){
                if(arr[i]<=mid){
                    count++;
                }
            }

            if(count>mid){
                ans = mid ;
                high = mid -1;
            }
            else{
                low = mid+1;
            }
        }
        System.out.println(ans);

    }
}