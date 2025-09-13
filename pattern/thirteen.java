/*
         *
        * *
       *   *
      *     *
     *********

*/
import java.util.*;
public class thirteen{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();

            for(int i=0;i<n;i++)
            {                
                for(int k=0;k<n-i-1;k++)
                {
                    System.out.print(" ");                    
                }
                for(int j=0;j<=i;j++)
                {
                    if((j==0 || j==i || i == n-1))
                    {                     
                        if(i==n-1 && j != n-1)
                        {
                            System.out.print("**");
                        }
                        else if(i == n-1 && j == n-1)
                        {
                            System.out.print("*");
                        }
                        else{
                            System.out.print("* ");
                        }
                    }
                    else
                    {
                        System.out.print("  ");
                    }
                }
                System.out.println("");
            }
            
    }

}