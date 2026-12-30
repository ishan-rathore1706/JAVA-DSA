// Given an integer array arr[] and an integer k, find and return the kth smallest element in the given array.

// Examples :

// Input: arr[] = [10, 5, 4, 3, 48, 6, 2, 33, 53, 10], k = 4
// Output: 5
// Explanation: 4th smallest element in the given array is 5.
// Input: arr[] = [7, 10, 4, 3, 20, 15], k = 3
// Output: 7
// Explanation: 3rd smallest element in the given array is 7.


package array;

public class kthSmallest {   
    public static void main(String[] args) {

    int arr[]={10,5,4,3,48,6,2,33,53,10};
    int k=3;
 int n=arr.length;
    for(int i=0;i<k;i++)
    {
        int ind=i;
        for(int j=i;j<n;j++)
        {
            if(arr[j]<arr[ind])
            ind=j;
        }
        int temp=arr[ind];
        arr[ind]=arr[i];
        arr[i]=temp;
    }
    System.out.println(arr[k-1]);
}
}