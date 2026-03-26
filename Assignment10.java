// There is an integer array nums sorted in non-decreasing order (not necessarily with distinct values). Before being passed to your function, nums is rotated at an unknown pivot index k ( 0 <= k< nums.length )
// such that the resulting array is [nums[k], nums[k+1], ..., nums[n-1],
// nums[0], nums[1], ..., nums[k-1]] (0-indexed). For example, [0,1,2,4,4,4,5,6,6,7] might be rotated at pivot
// index 5 and become [4,5,6,6,7,0,1,2,4,4] . Given the array nums after the rotation and an integer target ,
// return true if target is in nums , or false if it is not in nums .
// You must decrease the overall operation steps as much as possible.

public class Assignment10{
    public static boolean Search(int [] arr , int target){
        int n = arr.length;
        int low = 0 ;
        int high = n-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(arr[mid] == target){
                return true;
            }
            // index of bound se bachana hai
            else if(arr[low]==arr[mid] && arr[mid]==arr[high]){
                low++;
                high--;
            }
            //left side search
            else if(arr[low]<=arr[mid]){
                if(arr[low]<=target && target < arr[mid]){
                    high = mid - 1;
                }
                else{
                    low = mid + 1;
                }
            }
            //right side search 
            else{
                if(arr[mid]<target && target <= arr[high]){
                    low = mid + 1;
                }
                else{
                    high = mid - 1;
                }
            }
        }
        return false;
    }
    public static void main(String[] args){
        int [] arr = {2,5,6,0,0,1,2};
        int target = 7;
        
        boolean result = Search(arr,target);
        if(result){
            System.out.println("element found");
        }
        else{
            System.out.println("element not found");
        }
    }
}