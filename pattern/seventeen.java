/*
         1
        212
       32123
      4321234
       32123
        212
         1
*/
import java.util.*;
public class seventeen{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();

            for(int i=1;i<=n;i++)
            {
                for(int k=0;k<n-i;k++)
                {
                    System.out.print(" ");
                }
                int m=i;
                for(int j=1;j<=i;j++)
                {
                    System.out.print(m);
                    m--;
                }
                for(int j=2;j<=i;j++)
                {
                    System.out.print(j);                 
                }

                System.out.println();
            }

            for(int i=1;i<n;i++)
            {
                for(int k=n-i;k<n;k++)
                {
                    System.out.print(" ");
                }
                int m=n-i;
                for(int j=n;j>i;j--)
                {
                    System.out.print(m);
                    m--;
                }
                 for(int j=2;j<=n-i;j++)
                {
                    System.out.print(j);                    
                }
                System.out.println();
            }
    }

}