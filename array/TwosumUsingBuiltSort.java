package array;
import java.util.Arrays;
import java.util.Scanner;
public class TwosumUsingBuiltSort{
    
    public static void main(String args[])
    {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter length of array");
       int n=sc.nextInt();

       System.out.println("Enter elements of the array");
       int [] arr=new int[n];
       for(int i=0;i<n;i++)
       {
         arr[i]=sc.nextInt();
       } 
      Arrays.sort(arr);
      
       System.out.println("Enter the number whose sum you are looking for");
       int s=sc.nextInt();
 int i=0,j=n-1;
 boolean flag=true;
       while(i<j)
       {
        int sum=arr[i]+arr[j];
        if(sum==s)
        {
          System.out.print("Element found "+arr[i]+" "+arr[j]);
          flag=false;
          break;
        }
        if(sum>s)
          j--;

        else
          i++;
       }
       if(flag)
        System.out.println("Not found");
    }
  }