/*    1 2 3 4  17 18 19 20
        5 6 7  14 15 16
          8 9  12 13
            10 11
*/
import java.util.*;
public class twentyseven{

    public static int cal(int n)    
    {   int sum=0;
        for(int i=n;i>0;i--)
        {
                sum+=i;
        }
        return sum;
    }
    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();
            int temp = n;
            int jend = n*2;            
            int total = cal(n);
            //System.out.print(total);
            int secpart = total*2;
            int val =0;
            int temp2 =0;
            int it=1;

            val = secpart;            
            for(int i=0;i<n;i++)
            {
                for(int k=n-i;k<n;k++)
                {
                    System.out.print("  ");
                }
                for(int j=n;j>i;j--)
                {
                    System.out.print(it+" ");
                    it++;
                }
          
                for(int j=n;j>i;j--)
                {
                    val = (secpart - (j - (i+1)));
                    System.out.print(val+" ");    
                    if(j==n)              
                        temp2=val;
                }                                
                secpart=temp2-1;
                System.out.println("");

            }
            
          
    }

}