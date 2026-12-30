package array.Searching;

public class BinarySearch {
 public static void main(String[] args) {
    
 
   int arr[]={1,2,3,4,5,6};
//    int arr[]={6,5,4,3,2,1};
   int k=4;

    int low=0,high=arr.length-1,mid=0;
        boolean flag=true;
      
        while(low<=high)
        {
            mid=(low+high)/2;
            if(arr[mid]>k)
            high=mid-1;
            
            else if(arr[mid]<k)
            low=mid+1;
            
            else
            { 
                flag=false;
               break;
              
            }
        }
        if(flag)
            System.out.println(-1);

        else
            System.out.println(mid);


        //Binary Search in descending order array
          // int index=-1;
        //  while(low<=high)
        // {
        //     mid=(low+high)/2;
        //     if(arr[mid]<k)
        //     high=mid-1;
            
        //     else if(arr[mid]>k)
        //     low=mid+1;
            
        //     else
        //     { 
        //         index=mid;
        //        break;
              
        //     }
        // }
        // System.out.println(index);
}           
}