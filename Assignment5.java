// Given a number ‘n’. Predict whether ‘n’ is a valid perfect square or not.
import java.util.*;
public class Assignment5{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean ans = false;
        long low = 1 ;
        long high = n ;
        while(low<=high){
            long mid = low + (high-low)/2;
            if((long)mid*mid==n){
                ans = true;
                break;
            }
            else if((long)mid*mid>n){
                high = mid -1 ;
            }
            else if((long)mid*mid<n){
                low = mid + 1;
            }
        }
        System.out.println(ans);

    }
}