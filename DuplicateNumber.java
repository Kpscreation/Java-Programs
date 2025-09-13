import java.util.*;
public class DuplicateNumber{

    public static void main(String args[])
    {
        int[] arr = {1,2,3,1,2};  
        int flag=0;  
        
        ArrayList<Integer> NoDuplicateNumber = new ArrayList<Integer>();
        ArrayList<Integer> DuplicateNumber = new ArrayList<Integer>();

        for(int i=0;i<arr.length;i++)
        {
            if(i==0)
            {
                NoDuplicateNumber.add(arr[0]);                
            }
            else{                
                for(int no : NoDuplicateNumber)
                {
                    if(no == arr[i])
                    {
                        flag=1 ;
                        break;
                    }
                }
                if(flag == 1)
                {
                    DuplicateNumber.add(arr[i]);                    
                }
                else
                {
                    NoDuplicateNumber.add(arr[i]);                    
                }
            }
        }

        System.out.println("Unique Values : " + NoDuplicateNumber);
        System.out.println("Duplicate Values : " + DuplicateNumber);

    }

}