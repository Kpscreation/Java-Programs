public class SetOfPair{

    public static void main(String args[])
    {
        int[] arr={1,2,3,4};        
        int[] newarr;
        int[][] finalarr;
        int k=0;
        
        finalarr = new int[arr.length][arr.length];
        finalarr[0][0]=arr[0];
        for(int i=0;i<arr.length;i++)
        {                      
            k=0;
            for(int j=i+1;j<arr.length;j++)
            {        
                    System.out.print(finalarr[i][j]+""+arr[j]+",");                                
                    String val = arr[i]+""+arr[j];
                    int n = Integer.parseInt(val);
              //      newarr[k]=n;
                    finalarr[i][k]=n;
                    k++;
            }
            //finalarr[i][]
            System.out.println("");            
        }

        for(int i=0;i<finalarr.length-1;i++)
        {
            for(int j=0;j<finalarr[i].length-(i+1);j++)            
                System.out.print(finalarr[i][j]);

             System.out.println("");
        }

    }

}