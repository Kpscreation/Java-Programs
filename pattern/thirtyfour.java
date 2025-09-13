/*
       E D C B A
       D C B A
       C B A
       B A
       A
*/
import java.util.*;
public class thirtyfour{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();
            int alphabet = 64;
            int val = alphabet;

            for(int i=0;i<n;i++)
            {
                for(int j=n;j>i;j--)
                {
                    System.out.print((char) (val+j) + " ");
                }
                val = val - 1;
                System.out.println();
            }
    }

}
