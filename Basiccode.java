import java.util.*;
public class Basiccode{
    public static void main(String [] args){

        int [] arr ={10,15,21,34,81,105,180,500};
        int n = arr.length;

        boolean flag = false;

        int target = 24;

        int low = 0;
        int high = n-1;

        while(low <= high){
            int mid = (low + high)/2 ;
            if(arr[mid]<target){
                low = mid+1;
            }
            else if(arr[mid]>target){
                high = mid-1;
            }
            else if(arr[mid] == target){
                flag = true;
                break;
            }
        }

        if(flag!=true){
            System.out.println("target not achieved");
        }
        else{
            System.out.println("target achieved");
        }
    }
}