import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            for(int s1=1;s1<=n-i;s1++)
                System.out.print(" ");
            for(int j=1;j<=2*i-1;j++)
                if(j==1||j==2*i-1)
                    System.out.print("*");
                else 
                    System.out.print(" ");
             for(int s1=1;s1<=n-i;s1++)
                System.out.print(" ");
            System.out.println();
        }
        for(int i=n-1;i>=1;i--)
        {
            for(int s1=1;s1<=n-i;s1++)
                System.out.print(" ");
            for(int j=1;j<=2*i-1;j++)
                if(j==1||j==2*i-1)
                    System.out.print("*");
                else 
                    System.out.print(" ");
             for(int s1=1;s1<=n-i;s1++)
                System.out.print(" ");
            System.out.println();
        }
    }
}
