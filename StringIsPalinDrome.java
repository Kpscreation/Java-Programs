import java.util.*;
public class StringIsPalinDrome
{
    public static String Reverse(String oldString)
    {
        String newString="";
        int len=oldString.length(); 
        int j=0;
        for(int i=len-1;i>=0;i--)
        {
            newString+= oldString.charAt(i);            
            j++;
        }
        return newString;
    }


    public static void main(String args[])
    {       
        Scanner sc = new Scanner(System.in);        
        System.out.print("Enter The String : ");
        String old=sc.next();        

        String newString = Reverse(old);

        if(old.equals(newString))
        {
            System.out.println("String is PalinDrome");
        }
        else
        {
            System.out.println("String is not PalinDrome");
        }
    
    }        
}