// Q4 : Find First and Last Position of Element in Sorted Array

// method 1

import java.util.*;
public class firstandlast{
    public static void main(String [] args){
        int [] arr = {10,10,20,20,30};
        int [] ans  = new int[2];
        int n = arr.length;
        int target = 20  ; 

        int low  = 0 ;
        int high  = n-1 ;

        int sp = -1 ;
        int lp = -1 ;

        boolean flag = false ;

        while(low <= high){
            int mid  = low + (high - low) / 2 ;
            if(arr[mid]  == target){
                flag = true ;
                break;
            }

            else if(arr[mid] > target){
                high = mid -1;
            }

            else if(arr[mid] < target){
                low = mid + 1 ;
            }
        }

        if(flag == false){
            ans[0] = sp ;
            ans[1] = lp ;
            for(int ele : ans){
                System.out.print(ele + " ");
            }
            return ; // it stop the entire main function 
        }


        low = 0 ;
        high = n-1 ;

        int lb = n ;

        while(low <= high){
            int mid = low + (high - low) / 2;
            if(arr[mid]>=target){
                lb = Math.min(lb , mid);
                high = mid - 1 ;
            }
            else{
                low = mid + 1 ;
            }
        }

        sp = lb ;
        ans[0] = sp ;

        low = 0 ; 
        high  = n-1;
        
        int ub = n ;

        while(low <= high){
            int mid = low + (high - low) / 2;
            if(arr[mid]>target){
                ub = Math.min(ub , mid);
                high = mid - 1 ;
            }
            else{
                low = mid + 1 ;
            }
        }

        lp = ub -1;

        ans[1] = lp ;

        for (int ele : ans){
            System.out.print(ele + " ");
        }

    }
}