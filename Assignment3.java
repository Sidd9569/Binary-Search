// Given a matrix having 0-1 only where each row is sorted in increasing order, find the row with the
// maximum number of 1’s.
// 0 1 1 1
// 0 0 1 1
// 1 1 1 1 // this row has maximum 1s
// 0 0 0 0
public class Assignment3{
    public static void main(String [] args){
        int [][] arr = {{0,1,1,1},{0,0,1,1},{1,1,1,1},{0,0,0,0}};
        int m = arr.length ;
        int n = arr[0].length;
        int count = 0 ;
        int maxcount = 0 ;
        int maxrow = 0 ;
        int ans = -1;
        for(int i = 0 ; i < m ; i++){
            int low  = 0 ;
            int high  = n-1;
            while(low<=high){
                int mid = low + (high-low)/2;
                if(arr[i][mid] == 1){
                    ans = mid;
                    high = mid -1;
                }
                else{
                    low = mid + 1;
                }
            }
            if(ans!=-1){
                count = n - ans;
                if(maxcount<count){
                    maxcount = count ;
                    maxrow = i ; 
                }

            }
            
        }
        System.out.println("this row has highest no. of 1's -->>" + " " +maxrow);

    }
}