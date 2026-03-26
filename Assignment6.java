// Q6. You have n coins and you want to build a staircase with these coins. The staircase consists of k rows
// where the ith row has exactly i coins. The last row of the staircase may be incomplete.
// Given the integer n, return the number of complete rows of the staircase you will build.
public class Assignment6{
    public int arrangeSoln(int n){
        long low  = 1 ;
        long high = n;
        int ans = 0 ;
        while(low<=high){
            long mid = low + (high - low)/2;
            long coins = mid * (mid+1)/2;
            if(coins<=n){
                ans = (int)mid;
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return ans ;


    }
    public static void main(String [] args){
        Assignment6 obj = new Assignment6();
        int n = 5;
        System.out.println(obj.arrangeSoln(n));
    }
}