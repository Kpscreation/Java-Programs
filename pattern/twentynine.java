/*
29.    *        *
       **      **
       ***    ***
       ****  ****
       **********
       ****  ****
       ***    ***
       **      **
       *        *
*/
import java.util.*;
public class twentynine{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();

            for(int i=0;i<n;i++)
            {
                for(int j=0;j<=i;j++)
                {
                    System.out.print("*");                    
                }
                for(int k=0;k<n-(i+1);k++)
                {
                    System.out.print("  ");                    
                }
                for(int j=0;j<=i;j++)
                {
                    System.out.print("*");                    
                }
                System.out.println();                    
            }

             for(int i=1;i<n;i++)
            {
                for(int j=n;j>i;j--)
                {
                    System.out.print("*");                    
                }
                for(int k=n-i;k<n;k++)
                {
                    System.out.print("  ");                    
                }
                for(int j=n;j>i;j--)
                {
                    System.out.print("*");                    
                }
                System.out.println();                    
            }
    }

}