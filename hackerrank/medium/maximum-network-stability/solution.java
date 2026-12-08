import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        int max_c=0;
        for(int i=0;i<n;i++)
        {
            int z_c=0;
            for(int j=i;j<n;j++)
            {
                if(a[j]==0)
                {
                    z_c++;
                }
                if(z_c>k)
                    {
                        break;
                    }
                    max_c=Math.max(max_c,j-i+1);
            }
             
        }
        
        System.out.println(max_c);
    }
}
