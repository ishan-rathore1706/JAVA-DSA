// Given a sorted array arr[] and an integer k, find the position(0-based indexing) at which k is present in the array using binary search.

// If k doesn't exist in arr[] return -1. 
// If multiple occurrences are there, return the smallest index.
// Examples:

// Input: arr[] = [1, 2, 3, 4, 5], k = 4
// Output: 3
// Explanation: 4 appears at index 3.
// Input: arr[] = [11, 22, 33, 44, 55], k = 445
// Output: -1
// Explanation: 445 is not present.
// Input: arr[] = [1, 1, 1, 1, 2], k = 1
// Output: 0
// Explanation: 1 appears at index 0.
package array.Searching;

public class FirstOccurence {
     public static void main(String[] args) {
        
     int arr[]={1, 1,1,1,2};
     int k=6;

     //This is a possible solution but there are better solutions available

    int low=0,high=arr.length-1,mid=0;int index=-1;
    
           //  boolean flag=true;

//                 while(low<=high)
//                 {
//                     mid=(low+high)/2;
//                     if(arr[mid]>k)
//                     high=mid-1;

//                     else if(arr[mid]<k)
//                     low=mid+1;

//                     else
//                     {  
//                        flag=false;
//                          break;
//                     }
                    
                  
//                 }

//     if(flag)
//     System.out.println(-1);
    
//     else
//     {
//      while(mid>0&&arr[mid]==arr[mid-1])
// {
//     mid--;
// }
    
//    System.out.println(mid);
// }

while(low<=high)
{
    
                    mid=(low+high)/2;

                    if(arr[mid]>k)
                    high=mid-1;

                    else if(arr[mid]<k)
                    low=mid+1;

                    else
                    {  
                        index=mid;
                        high=mid-1;
                    }
}
System.out.println(index);
}
}