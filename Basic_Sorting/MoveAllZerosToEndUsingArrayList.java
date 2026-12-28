package Basic_Sorting;
import java.util.ArrayList;
public class MoveAllZerosToEndUsingArrayList {
    
    public static void main(String[] args) {


        int []a={1,0,0,-2,3,0,4,8,0,10,12};
        ArrayList<Integer> arr=new ArrayList<>();
          int z=0;
        int n=a.length;
        for(int i=0;i<n;i++)
        {
            if(a[i]==0)
                z++;

            else
            arr.add(a[i]);
        } 
           for(int i=0;i<z;i++)
           {
             arr.add(0);
           }
           for(int i=0;i<n;i++)
           {
            a[i]=arr.get(i);
           }
           for(int ele:a)
            System.out.print(ele+" ");
}
}