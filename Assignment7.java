// Write a program to apply binary search in array sorted in decreasing order.
public class Assignment7{
    public static void main(String [] args){
        int [] arr = {90,80,70,60,50};
        int n = arr.length;
        int target = 55;
        int low = 0 ;
        int high = n-1;
        boolean flag = false ;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(arr[mid] == target){
                flag = true;
                break;
            }
            else if (arr[mid]>target){
                low = mid + 1;
            }
            else{
                high = mid -1;
            }
        }

        if(flag!=false){
            System.out.println("target found");
        }
        else{
            System.out.println("target  not found");
        }
    }
}