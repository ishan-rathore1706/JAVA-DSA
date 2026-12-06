package Basic_Sorting;
public class BubbleSort {
public static void print(int a[])
{
    for(int ele: a)
    {
        System.out.print(ele+" ");
    }
    System.out.println();
}
 public static void main(String[] args) {
    int[] arr={5,-2,6,7,2,0,7,2};
    int n=arr.length;
    print(arr);
    //boolean isSort=true;

    // for(int i=0;i<n-1;i++)
    // {
    //      for (int j = 0; j <n-1-i; j++) 
    //     {
    //      if(arr[j]>arr[j+1])
    //      {
    //         int t=arr[j];
    //         arr[j]=arr[j+1];
    //         arr[j+1]=t;
        
    //      }
    // }

  //Bubble sort optimized
//    for(int i=0;i<n-1;i++)
//     {

//      for(int j=0;j<n-1;j++)
//      {
//         if(arr[j]>arr[j+1])
//             isSort=false;
//         break;
//      }
//              if(isSort==true)
//                 break;

//          for (int j = 0; j <n-1-i; j++) 
//         {
//          if(arr[j]>arr[j+1])
//          {
//             int t=arr[j];
//             arr[j]=arr[j+1];
//             arr[j+1]=t;
        
//          }
//     }
//  }
//Bubbe sort optimized using swap variable
  for(int i=0;i<n-1;i++)
    {

     int swap=0;
         for (int j = 0; j <n-1-i; j++) 
        {
         if(arr[j]>arr[j+1])
         {
            int t=arr[j];
            arr[j]=arr[j+1];
            arr[j+1]=t;
            swap++;
        
         }
         
    }
    if(swap==0)
            break;
}
   print(arr);
 }}
