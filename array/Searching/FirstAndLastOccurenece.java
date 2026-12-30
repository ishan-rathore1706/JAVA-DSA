package array.Searching;

import java.util.ArrayList;

public class FirstAndLastOccurenece {
    
    public static void main(String[] args) {
        
        int arr[]={7,7,9,10,10};
        int k=6;
        ArrayList<Integer> a=new ArrayList<>();
        int low=0;int high=arr.length-1;int index=-1;
        while(low<=high)
        {

                          int  mid=(low+high)/2;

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
        a.add(index);
         low=0;high=arr.length-1; index=-1;
        while(low<=high)
        {

                            int mid=(low+high)/2;

                            if(arr[mid]>k)
                            high=mid-1;

                            else if(arr[mid]<k)
                            low=mid+1;

                            else
                            {  
                                index=mid;
                                low=mid+1;
                            }
        }
       
        a.add(index);
        System.out.println(a);
    }
}
