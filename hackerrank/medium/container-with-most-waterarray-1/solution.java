import java.io.*;
import java.util.*;

public class Solution {
    static int min(int a,int b)
    {
        if(a<b) return a;
        else return b;
    }

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int i=0;
        int j=a.length-1;
        int r=0;
        while(i<j)
        {
            int w=j-i;
            int h=min(a[i],a[j]);
            int l=w*h;
            if(r<l) r=l;
            if(a[i]<a[j]) i++;
            else j--;
        }
       System.out.println(r); 
    }
}
