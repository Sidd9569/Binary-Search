//upperbound concept

import java.util.*;
public class upperbound{
    public static void main(String [] args){
        int [] arr ={10,20,30,30,40,50,60,70};
        int n = arr.length;

        int x = 30; //as target

        int ub = n; // as upper bound

        int low = 0;
        int high = n-1;

        while(low<=high){
            int mid = low + (high - low)/2;
            if(arr[mid]>x){
                ub = Math.min(ub,mid);
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        System.out.println(ub);
    }
}