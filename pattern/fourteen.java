/*
     *********
      *     *
       *   *
        * *
         *
*/
import java.util.*;
public class fourteen{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();

            for(int i=0;i<n;i++)
            {                
                for(int k=n-i;k<n;k++)
                {
                    System.out.print(" ");                    
                }
                for(int j=n-1;j>=i;j--)
                {
                    if((j==n-1 || j==i || i == 0))
                    {                     
                        if(i==0 && j == n-1)
                        {
                            System.out.print("*");
                        }
                        else if(i == 0 && j != n-1)
                        {
                            System.out.print("**");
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