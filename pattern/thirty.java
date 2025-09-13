/*
            1
          2 1 2
        3 2 1 2 3
      4 3 2 1 2 3 4
    5 4 3 2 1 2 3 4 5
*/
import java.util.*;
public class thirty{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();

            for(int i=1;i<=n;i++)
            {
                for(int k=0;k<n-i;k++)
                {
                    System.out.print("  ");
                }
                for(int j=i;j>0;j--)
                {
                    System.out.print(j + " ");
                }
                for(int j=2;j<=i;j++)
                {
                    System.out.print(j + " ");
                }
                System.out.println();
            }


    }    
}