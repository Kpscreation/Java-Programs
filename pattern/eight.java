/*
        *
       ***
      *****
     *******
    *********
*/
import java.util.*; 
public class eight{

    public static void main(String args[])
    {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no : ");
        int n = sc.nextInt();
        int end = n*2;        
        int m=1;
            for(int i=1;i<=end;i++)
            {

                if(i%2 != 0)
                {                                  
                    for(int k=0;k<n-m;k++)
                    {
                        System.out.print(" ");                        
                    }
                    m++;                                            

                    for(int j=0;j<i;j++)
                    {
                        System.out.print("*");
                    }
                    System.out.println(" ");
                }
            }


    }
}