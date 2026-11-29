package array;
import java.util.ArrayList;
import java.util.Collections;
public class AddingOneAnotherMethod {
    public static void main(String[] args) {
        
    
    int[] arr={9,9,7};
    int c=1;
 ArrayList<Integer> a=new ArrayList<>(); 
     for(int i=arr.length-1;i>=0;i--)
     {
        if(arr[i]+c==10)
        {
            a.add(0);
            c=1;
            
        }
        else
        {
           a.add(arr[i]+c);
           c=0;
        }

     }
     if(c==1)
            {
                a.add(1);
            }
     
     Collections.reverse(a);
    System.out.println(a);
}
}