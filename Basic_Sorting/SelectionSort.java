package Basic_Sorting;

public class SelectionSort {
    public static void main(String[] args) {
        
    
    int [] arr={8,4,1,9,-3,6,5};
     int n=arr.length;

    for(int i=0;i<n-1;i++)
    {
        
        int index=i;
        for(int j=i;j<n;j++)
        {
            if(arr[index]>arr[j])
            {
               
                index=j;
        }
    }
     int temp=arr[index];
     arr[index]=arr[i];
         arr[i]=temp;
    }

    //    for(int i=n-1;i>=1;i--)       // here we are taking the largest element and putting it at end 
    // {
        
    //     int index=i;
    //     for(int j=i-1;j>=0;j--)
    //     {
    //         if(arr[index]<arr[j])
    //         {
               
    //             index=j;
    //     }
    // }
    //  int temp=arr[index];
    //  arr[index]=arr[i];
    //      arr[i]=temp;
    // }
    for(int ele:arr)
    {
        System.out.print(ele+" ");
    }
}
}