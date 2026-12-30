package array;
import java.util.*;
public class UnionOF2SortedArray {
    public static void main(String[] args) {
        
    
    int a[]={4,5,7,7};
    int b[]={3,4,6,8};
    ArrayList <Integer> arr=new ArrayList<>();
     int i=0,j=0;int m=0;
     int min=a[i]>b[j]?b[j]:a[i];
     
      arr.add(min);
         while(i<a.length&&j<b.length)
         {
             if(a[i]==b[j])
         
         {  if(arr.get(m)!=a[i]&&arr.get(m)!=b[j])
         {
             arr.add(a[i]);
             i++;
             j++;
             m++;
         }
         else
         {
            i++;
            j++;
         }
         }
        else if(a[i]<b[j])
        {
            if(arr.get(m)==a[i])
                i++;
            else{
            arr.add(a[i]);
          i++;
          m++;
        }
    }
        else  
          {
            if(arr.get(m)==b[j])
            {
            j++;
            }
            else
            {
        arr.add(b[j]);
          j++;
          m++;
          }
         
        }
        }
    
        while(i<a.length)
        {
            if(arr.get(m)!=a[i])
            {
                m++;
                arr.add(a[i++]);


            }
            else
                i++;
        }
        while(j<b.length)
        {
            if(arr.get(m)!=b[j])
            {
                m++;
                arr.add(b[j++]);
            }
            else
                j++;
        }
        
    for(int ele:arr)
        System.out.print(ele+" ");
}}