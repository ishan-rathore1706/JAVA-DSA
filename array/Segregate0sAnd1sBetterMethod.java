package array;

public class Segregate0sAnd1sBetterMethod {
    
public static void main(String[] args) {
    int arr[]={0,0,1,0,1,0};

    int i=0;int n=arr.length;int j=n-1;
    while(i<j)
    {
        if((arr[i]==1)&&(arr[j]==0))
        {
            int temp=arr[i];       
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
           
        }
        else if((arr[i]==1)&&(arr[j]==1))
        {

           j--;

        }
        else if((arr[i]==0)&&(arr[j]==0))
        {

            i++;
        }
        else
        {
            i++;
            j--;
        }

    }
      for(int ele: arr)
    {
        System.out.print(ele+" ");
    }
    
}
}