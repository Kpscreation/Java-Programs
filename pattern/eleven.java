/*
     * * * * *
      * * * *
       * * *
        * *
         *
*/
import java.util.*;
public class eleven{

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
                for(int j=n;j>i;j--)
                {
                    System.out.print("* ");
                }
                System.out.println("");
            }

            
    }

}