/*
       E
       D E
       C D E
       B C D E
       A B C D E

*/
import java.util.*;
public class thirtytwo{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();
            int alphabet = 65;
            int val = alphabet  + (n-1);
            for(int i=1;i<=n;i++)
            {                            
                for(int j=0;j<i;j++)
                {                    
                    System.out.print((char)(val+j) + " ");
                }
                val = val - 1;
                System.out.println();
            }
    }    

}