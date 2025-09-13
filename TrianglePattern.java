public class TrianglePattern
{
	public static void main(String args[])
	{
		int n=20;
		for(int i=0;i<n;i++)
		{
				for(int k=0;k<n-i;k++)
				{
					System.out.print(" ");
				}
				for(int j=0;j<=i;j++)			
				{
					if(i==0 || i==n-1 || j==0 || j == n-1)
					{		
						System.out.print("*");
					}
					else{
						System.out.print("  ");
					}
				}
				
				System.out.println(" ");					
		}
	}

}