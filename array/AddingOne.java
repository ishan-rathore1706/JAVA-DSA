package array;

import java.util.ArrayList;

public class AddingOne {
    public static void main(String[] args) {
        
    
    int[] arr={9,9,9};
       ArrayList<Integer> a=new ArrayList<>();
        for(int i=0;i<arr.length;i++)
       {
           a.add(arr[i]);
       }
       for(int i=a.size()-1;i>=0;i--)
            {
        if(a.get(i)!=9)
        {
            a.set(i,a.get(i)+1);
            break;
        }
       else
    {
                a.set(i,0);
                  if(i==0)
            {
                a.add(i,1);
            }
                
            }  
        }
          System.out.println(a);

    }
}
