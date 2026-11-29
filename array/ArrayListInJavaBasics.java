package array;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayListInJavaBasics {
    public static void main(String[] args) {
        ArrayList<Integer> arr=new ArrayList<>();
        arr.add(5);
        arr.add(78);
        arr.add(14);
        arr.add(63);
        arr.add(7);
        arr.add(59);
        arr.add(45);
        System.out.println(arr.get(2)); // arr[2]

        arr.set(3,69);      // arr[3]=69

        System.out.println(arr.get(3)); 

        System.out.print(arr); // print whole array using loop in backend
        
        int n=arr.size(); // works as arr.length

        System.out.println("\n"+n);

        for (int i = 0; i < n; i++) {   // printing like normal array
            System.out.print(arr.get(i)+" ");
        }
        System.out.println();
 for( int ele:arr)  // works same for foreach loop
 {
    System.out.print(+ele+" ");
 }
 arr.add(1,100); // shifts all the variables from given index one step  forward and put given element
 System.out.println("\n"+arr.get(1));
System.out.println();
System.out.print(arr);
System.out.println();
 arr.remove(arr.size()-1); // remove function used to remove element from that positon , generally used to remove last element
 System.out.print(arr);


 System.out.println();

    Collections.reverse(arr); // reverse the array list
System.out.print(arr);
int i=0; int j=arr.size()-1;
while(i<j)   // reversing using normal technique
{
    int t=arr.get(i);
    arr.set(i,arr.get(j));
    arr.set(j,t);
    i++;
    j--;
}
System.out.println();
    System.out.print(arr);

}}