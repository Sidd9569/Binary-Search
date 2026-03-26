// Q2. Given a sorted binary array, efficiently count the total number of 1’s in it.
public class Assignment2{
    public static void main(String [] args){
        int [] arr = {0,0,0,0,1,1};
        int n = arr.length ;
        int count = 0 ;
        int low = 0 ;
        int high = n-1;
        while(low<=high){
            int mid  = low + (high-low)/2;
            if(arr[mid]==1){
                count++;
                low = mid + 1;
            }
            else if(arr[mid]<1){
                low = mid + 1 ;
            }
            else{
                high = mid - 1;
            }
        }
        System.out.println(count);
    }
}