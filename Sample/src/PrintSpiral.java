
public class PrintSpiral {

	
	 static void printMatrix(int m, int n, int a[][])
	    {
		 	for(int i=0;i<m;i++)
		 	{
		 		for(int j=0;j<n;j++)
		 		{
		 			System.out.println(a[i][j]);
		 		}
		 	}
	    }
	 static void spiralPrint(int m, int n, int a[][])
	 {
		 
	 }
	 
	 
	 public static void main(String[] args)
	    {
		 int R = 3;
	        int C = 3;
	        int a[][] = { { 1, 2, 3 },
	                      {4,5,6 },
	                      { 7,8,9} };
	        
	        // Function Call
	        printMatrix(R,C,a);
	          spiralPrint(R, C, a);
		 
	    }
}
