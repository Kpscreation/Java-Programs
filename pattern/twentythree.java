/*
23.        *      *
         *   *  *   *
       *      *      *
*/
import java.util.*;
public class twentythree{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();

            for(int i=0;i<n;i++)
            {
                for(int k=0;k<n-i;k++)
                {
                    System.out.print(" ");
                }
                for(int j=0;j<=i;j++)
                {
                    if(j==0 || j==i)
                    {
                        System.out.print("* ");
                    }
                    else{
                        System.out.print("  ");
                    }
                }

                for(int k=0;k<n-(i+2);k++)
                {
                    System.out.print("  ");
                }
                for(int j=0;j<=i;j++)
                {
                    if(j==0 || j==i)
                    {
                        if(i==n-1 && j == 0)
                            System.out.print("");
                        else
                            System.out.print("* ");
                        
                    }
                    else{
                        System.out.print("  ");
                    }
                }
                System.out.println();
            }
    }

}