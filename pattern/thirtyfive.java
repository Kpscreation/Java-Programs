/*
       1      1
       12    21
       123  321
       12344321
*/
import java.util.*;
public class thirtyfive{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();

            for(int i=1;i<=n;i++)
            {
                for(int j=1;j<=i;j++)
                {
                    System.out.print(j);
                }
                for(int k=1;k<=n-i;k++)
                {
                    System.out.print("  ");
                }                          
                for(int j=i;j>0;j--)
                {
                    System.out.print(j);
                }
                System.out.println();
            }                                  
    }

}
