/*
       a
       B c
       D e F
       g H i J
       k L m N o
*/
import java.util.*;
public class thirtythree{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();
            int m = 1;
            for(int i=0;i<n;i++)
            {
                for(int j=0;j<=i;j++)
                {
                    if(m %2 == 1)
                    {
                        System.out.print((char) (96 + m) + " ");
                    }
                    else
                    {
                        System.out.print((char) (64 + m) + " ");                        
                    }
                    m++;
                }       
                System.out.println();
            }

    }

}