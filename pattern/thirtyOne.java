/*
31.      4 4 4 4 4 4 4  
         4 3 3 3 3 3 4   
         4 3 2 2 2 3 4   
         4 3 2 1 2 3 4   
         4 3 2 2 2 3 4   
         4 3 3 3 3 3 4   
         4 4 4 4 4 4 4   

*/
import java.util.*;
public class thirtyOne{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();
            
            for(int i=n;i>0;i--)
            {                               
                for(int j=n;j>0;j--)
                {                                      
                    if(i<j)
                    {
                        System.out.print(j+" ");
                    }
                    else
                        System.out.print(i+" ");
                }       
                
                for(int j=2;j<=n;j++)
                {                                      
                    if(i<j)
                    {
                        System.out.print(j+" ");
                    }
                    else
                        System.out.print(i+" ");
                }                                
                System.out.println();
            }

             for(int i=2;i<=n;i++)
            {                               
                for(int j=n;j>0;j--)
                {                                      
                    if(j>i)
                    {
                        System.out.print(j+" ");
                    }
                    else
                        System.out.print(i+" ");
                }       
                
                for(int j=2;j<=n;j++)
                {                                      
                    if(i<j)
                    {
                        System.out.print(j+" ");
                    }
                    else
                        System.out.print(i+" ");
                }                                
                System.out.println();
            }
    }

}