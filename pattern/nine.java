import java.util.*;
public class nine{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no: ");
            int n = sc.nextInt();
            int temp = n;
            n = n*2;
            int m=0;

            for(int i=1;i<=n;i++)
            {
                if(i % 2 != 0)
                {
                    for(int k=temp-m;k<temp;k++)
                    {
                        System.out.print(" ");
                    }
                    m++;
                    for(int j=n;j>i;j--)
                    {
                    System.out.print("*");
                    }
                    System.out.println(" ");
                }
            }
    }

}