package Basic_Sorting;
class MoveAllZerosToEndBestMethod
{
    public static void main(String[] args) {
        int []arr={1,0,0,-2,3,0,4,8,0,10,12};
      int n=arr.length;
      int j=0;
        for(int i=0;i<n;i++)
        {  
            if(arr[i]!=0)
            {
           
              {
                   int temp=arr[j];
                    arr[j]=arr[i];
                    arr[i]=temp;
              }
                j++;
            }
        
        }
        for(int ele:arr)
            System.out.print(ele+" ");
    }
}