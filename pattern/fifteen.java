/*
         *
        * *
       *   *
      *     *
     *       *
      *     *
       *   *
        * *
         *
*/
import java.util.*;
public class fifteen{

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
                    if(j == 0 || j == i)
                    {
                        System.out.print("* ");
                    }
                    else
                    {
                        System.out.print("  ");
                    }
                }
                System.out.println("");
            }

            for(int i=1;i<n;i++)
            {                
                for(int k=n-i;k<=n;k++)
                {
                    System.out.print(" ");                    
                }
                for(int j=n;j>i;j--)
                {
                    if(j == n || j == i+1)
                        System.out.print("* ");                    
                    else
                        System.out.print("  ");                    
                }
                System.out.println("");
            }

    }

}