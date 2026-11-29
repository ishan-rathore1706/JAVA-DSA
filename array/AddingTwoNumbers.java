package array;
import java.util.ArrayList;
import java.util.Collections;
public class AddingTwoNumbers {
    
      public static void main(String[] args) {
        
    int[] arr1={9,9,7};
  int[] arr2={4,6,2,5};
  int n1=arr1.length;
  int n2=arr2.length;
  int n,c=0;int n3;
  if(n1>n2)
  {
   
    n=n1;
    n3=n2;
  }
  else
  {
    
    n=n2;
    n3=n1;
  }
  
  int sum;
 ArrayList<Integer> a=new ArrayList<>(); 

     for(int i=n-1;i>=0;i--)
     { 
        if(n2>n1){

        if(n3<=0)
        {
            sum=0+arr2[i]+c;
        }
         
        else{
        sum=arr1[n3-1]+arr2[i]+c;
        }

        if(sum>9)
{
       a.add(sum%10);
       c=sum/10;
}
   else{
    a.add(sum);
    c=0;
   }

    n3--;

        }
        else
        {
       if(n3<=0)
       {
        sum=arr1[i]+0+c;
       }
   else
   {
    sum=arr1[i]+arr2[n3-1]+c;
   }
        
        if(sum>9)
{
       a.add(sum%10);
       c=sum/10;
}
   else{
    a.add(sum);
    c=0;
   }

        n3--;
        }
     }
     if(c!=0)
     {
        a.add(c);
     }
    
     
     Collections.reverse(a);
    System.out.println(a);
}
}

