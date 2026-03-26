// Q8. You have a sorted array of infinite numbers, how would you search an element in the array?
public class Assignment8{
    public static int search(int [] arr , int target){
        int low = 0 ;
        int high = 1;

        while(arr[high]<target){
            low = high;
            high = high * 2;

            if(high >= arr.length){
                high = arr.length -1;
                break;
            }
        }
        return binarySearch(arr,low,high,target);
    }
    public static int binarySearch(int [] arr , int low , int high , int target){
        while(low<=high){
            int mid = low + (high-low)/2;
            if(arr[mid] == target){
                return mid ;
            }
            else if(arr[mid]<target){
                low =  mid + 1;
            }
            else{
                high =  mid - 1;
            }
        }
        return -1;
    }

    public static void main(String [] args){
        int [] arr = {1,2,5,6,7,20,25,30};
        int target = 25;
        int result = search(arr,target);

        if(result!=-1){
            System.out.println("element found at index:> " + result );
        }
        else{
            System.out.println("element not found");
        }
    }
}