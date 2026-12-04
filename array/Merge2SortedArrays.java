package array;

public class Merge2SortedArrays {
    public static void main(String[] args) {
        
    
    int a[]={1,3,5,7};
    int[] b={0,2,6,8,9};
int c[]=new int[a.length+b.length];
    int i=a.length-1,j=b.length-1;int k=c.length-1;
  
    while((i>=0)&&(j>=0))
    { 
         if(a[i]>b[j])
        {
            c[k--]=a[i--];
        
        }
        else{
            c[k--]=b[j--];
        }
    
    }

        while(j>=0)
        {

        
        c[k--]=b[j--];
    }
    
     while(i>=0)
    {

    
        c[k--]=a[i--];
    }
for(int ele: c)
{
    System.out.print(ele+" ");
}
}}