// Input: nums = [-3,-2,-1,0,0,1,2]
// Output: 3
// Explanation: There are 2 positive integers and 3 negative integers. The maximum count among them is 3.

package array.Searching;

public class MaximumCountoOfPositiveIntegerAndNegativeInteger {
    public static void main(String[] args) {
        
    
    int arr[]={-1,-2,-3,0,4,5};
int neg=0;int pos=0;
    int low=0,high=arr.length-1;
    while(low<=high)
    {
        int mid=(low+high)/2;
        
        if(arr[mid]<0)
        {
         neg=mid+1;
            low=mid+1;
        }
        else if(arr[mid]>0)
        { 
            if(arr[mid-1]!=0)
        {
            pos=mid+1-neg;
            low=mid+1;
        }
        else
        {
       pos=mid-neg;
       low=mid+1;
        }
        }
        else
        {
            low++;
        }
    } 
    System.out.println(neg);

 
 

    System.out.println(pos);
}}