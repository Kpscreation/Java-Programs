/*
25.       *****
         *   *
        *   *
       *   *
      *****
*/
import java.util.*;
public class twentyfive{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();

            for(int i=0;i<n;i++)
            {
                for(int k=n-i;k>0;k--)
                {
                    System.out.print(" ");
                }
                for(int j=0;j<n;j++)
                {
                    if(i==0 || i== n-1 || j == 0 || j==n-1)
                    {
                        System.out.print("*");
                    }
                    else{
                        System.out.print(" ");
                    }                    
                }
                System.out.println();
            }


    }

}