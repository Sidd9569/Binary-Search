// You are given an m x n integer matrix matrix with the following two properties:
// >>0 Each row is sorted in non-decreasing order. 
// >>0 The first integer of each row is greater than the last integer of the previous row.
// Given an integer target , return true if target is in matrix or false otherwise.
// You must write a solution in O(log(m * n)) time complexity. explain  any leetcode question on this 
public class Assignment9{
    public static boolean Search(int [][] arr,int target){
        int m = arr.length;
        int n = arr[0].length;
        
        int low = 0 ;
        int high =  m*n - 1;
        while(low<=high){
            int mid = low + (high-low)/2;

            int row = mid / n;
            int col = mid % n;

            int value = arr[row][col];
            if(value==target){
                return true;
            }
            else if(value<target){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return false;
    }
    public static void main(String [] args){
        int arr [][] = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
        int target = 44 ;
        boolean result = Search(arr,target);
        if(result){
            System.out.println("element found");
        }
        else{
            System.out.println("element not found");
        }
    }
}