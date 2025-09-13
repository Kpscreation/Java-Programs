import java.util.*;
public class DuplicateNumberOccurances{

    public static void main(String args[])
    {              
        int[] arr = {1,2,3,1,2,1,4,1,5,2};  
        int flag=0;  
        int val =0;
        ArrayList<Integer> NoDuplicateNumber = new ArrayList<Integer>();
        HashMap<Integer,Integer> DuplicateNumber = new HashMap<Integer,Integer>();


        for(int i=0;i<arr.length;i++)
        {            
            val=0;
             if(!DuplicateNumber.containsKey(arr[i]))                
                {
                    flag=0;
                    for(int j=i+1;j<arr.length;j++)
                    {                                          
                        if(arr[i]==arr[j])                    
                        {
                            val++;
                            flag=1;
                            DuplicateNumber.put(arr[i],val);
                        }                
                    }
                    if(flag==0)
                    {
                        NoDuplicateNumber.add(arr[i]);
                    }
                }
        }

        System.out.println("Unique Values : " + NoDuplicateNumber);
        System.out.println("Duplicate Values : " + DuplicateNumber);

    }

}