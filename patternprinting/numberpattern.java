package patternprinting;

import java.util.Scanner;

public class numberpattern {
    
     public static void main(String args[])
    {
        System.out.println("Enter value of n");
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();

        for(int i=1;i<=n;i++)
        {
        for(int k=1;k<=n-i;k++)
        {
            System.out.print("  ");
        }

            for(int j=1;j<=i;j++)
            {
        
             System.out.print(j+" ");
                

            }
            System.out.println();
        }
    }
}
