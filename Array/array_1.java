/*
    write a program to sort array like 
    int array [] = {1,2,3,4,5,6,7,8,9,10}
    output = {1,10,2,9,3,8,4,7,5,6}
*/
import java.util.*;
public class array_1
{
    public static void show(int[] arr)
    {
            for(int i=0;i<arr.length;i++)
            {
                System.out.print(arr[i]+" ");
            }
    }
    
    public static void main(String args[])
    {            
            Scanner sc = new Scanner(System.in);
            System.out.print("How many element you want to enter : ");                    
            int n = sc.nextInt();            
            int [] asc= new int[n];
            int [] dsc= new int[n];
            int [] finala= new int[n];                        
            int[] arr = new int[n];            
            System.out.println("Enter Array Element: ");
            for(int i=0;i<n;i++) {
                arr[i]=sc.nextInt();
            }
            for(int i=0;i<n;i++)
            {
                for(int j=i+1;j<n;j++)
                {
                    if(arr[i] >= arr[j])
                    {
                        int temp= arr[i];
                        arr[i]=arr[j];
                        arr[j] = temp;                         
                    }                                     
               }

            }

            for(int i=0;i<n;i++)
            {
                asc[i] = arr[i];
            }

            for(int i=0;i<n;i++)
            {
                for(int j=i+1;j<n;j++)
                {
                    if(arr[i] <= arr[j])
                    {
                        int temp= arr[i];
                        arr[i]=arr[j];
                        arr[j] = temp;                         
                    }                                     
               }

            }
            
            for(int i=0;i<n;i++)
            {
                dsc[i] = arr[i];
            }
                        
            int j=0;
            for(int i=0;i<n;i++)
            {
                if(asc[i] == dsc[i])
                {
                    finala[j] = asc[i];
                    break;
                }
                else
                {                    
                    finala[j]=asc[i];

                     if(n-1 != j) 
                        j++;
                    finala[j] = dsc[i];                    
                    if(n-1 != j)                    
                        j++;                    
                }
            }
            System.out.println();
            show(asc);
            System.out.println();
            show(dsc);
            System.out.println();           
            show(finala);
                    
    }
}