// Given a positive integer n, find the square root of n. If n is not a perfect square, then return the floor value.

// Floor value of any number is the greatest Integer which is less than or equal to that number.

// Examples:

// Input: n = 4
// Output: 2
// Explanation: Since 4 is a perfect square, its square root is 2.
// Input: n = 11
// Output: 3
// Explanation: Since 3² ≤ 11 < 4², the floor of √11 is 3.
// Input: n = 1
// Output: 1
// Explanation: 1 is a perfect square, so its square root is 1.

package array.Searching;

public class SquareRoot {
    public static void main(String[] args) {      
        int n=779;
        int low=1,high=n;
        if(n==0)
        System.out.println(0);
        int index=1;
        while(low<=high)
        {
              int  mid=low+(high-low)/2;  // Calculating mid this way prevents integer overflow error
            
            if((mid)<=n/mid)       // mid * mid <=n can be written as mid <=n/mid to prevent integer overflow
            {
                index=mid;
                low=mid+1;
            }
            else
            {
                high=mid-1;
            }
        }
    System.out.println(index);
    }
    }

