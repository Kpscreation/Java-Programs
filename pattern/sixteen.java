/*
              1                     
            1   1                   
          1   2   1                 
        1   3   3   1               
      1   4   6   4   1             
    1   5  10  10   5   1           
   1   6  15 20  15  6   1          
        
*/
import java.util.*;
import java.lang.Math;

public class sixteen{

    public static void main(String args[])
    {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the no : ");
            int n = sc.nextInt();                        
            int one=1;
            int val=0;
            ArrayList<Integer> arr = new ArrayList<Integer>();
            ArrayList<Integer> temp = new ArrayList<Integer>();
            arr.add(1);
            arr.add(1);
            for(int i=0;i<n;i++)
            {                                
                for(int k=0;k<n-i;k++)
                {
                    System.out.print(" ");
                }
                for(int j=0;j<=i;j++)
                {   
                    if(j==0 || j==i)                                  
                    {
                        System.out.print(one+" ");      
                        temp.add(1);
                    }
                    else
                    {
                            if(j == 1)
                            {
                                val = arr.get(j) + 1;
                                System.out.print(val +" ");
                                temp.add(val);
                                val=0;
                            }
                            else if(j == i-1)
                            {
                                val = arr.get(j-1) + 1;
                                System.out.print(val + " ");
                                temp.add(val);
                                val=0;
                            }
                            else{
                                val = arr.get(j-1) + arr.get(j);
                                System.out.print(val + " ");
                                temp.add(val);
                                val=0;
                            }                                                
                    }                                                
                }   
                arr.clear(); 
                for(int m=0;m<temp.size();m++)             
                {
                    arr.add(temp.get(m));
                }
                temp.clear();
                System.out.println("");
            }
    }

}