// Given an array arr[] where no two adjacent elements are same, find the index of a peak element. An element is considered to be a peak if it is greater than its adjacent elements (if they exist).

// If there are multiple peak elements, Return index of any one of them.

// Note: Consider the element before the first element and the element after the last element to be negative infinity.

// Examples :

// Input: arr = [1, 2, 4, 5, 7, 8, 3]
// Output: 5
// Explanation: arr[5] = 8 is a peak element because arr[4] < arr[5] > arr[6].
// Input: arr = [10, 20, 15, 2, 23, 90, 80]
// Output: 5
// Explanation: Elements 20 at index 1 and 90 at index 5 are both peak elements since 10 < 20 > 15 and 23 < 90 > 80, respectively. Either of these indices is accepted as a valid answer.

package array.Searching;

public class PeakIndexInMountainArray {
    public static void main(String[] args) {
        int arr[]={1,3,2};
    //      int low=0,high=arr.length-1;
    //  int index=-1;
        // while(low<=high)
        // {
        //     int mid=(low+high)/2;
        //     if(mid!=0&&mid!=arr.length-1)
        //     {
        //     if(arr[mid]>arr[mid-1]&&arr[mid]>arr[mid+1])
        //     {
        //         index=mid;
        //         break;
        //     }
            
        //     else if(arr[mid]>arr[mid+1])
        //     {
        //         high=mid-1;
        //     }
        //     else
        //     {
        //         low=mid+1;
        //     }
        //     }
        //     else if(mid==arr.length-1)
        // {
        //     index=mid;
        //     break;
        // }
        // else
        // {
        //     index=arr[mid]>arr[mid+1]?mid:mid+1;
        //     break;
        // }
        // }
        // System.out.println(index);

        // better technique
  int low=1,high=arr.length-2;
     int index=-1;
      while(low<=high)
        {
            int mid=(low+high)/2;
            
            if(arr[mid]>arr[mid-1]&&arr[mid]>arr[mid+1])
            {
                index=mid;
                break;
            }
            
            else if(arr[mid]>arr[mid+1])
            {
                high=mid-1;
            }
            else
            {
                low=mid+1;
            }
            }
            System.out.println(index);
    }
}
