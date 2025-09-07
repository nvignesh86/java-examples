
public class PrintPattern {
	
	public static void print(int n) {
		for(int i=n;i>0;i--) {
			for(int j=i;j>0;j--) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
	
	public static void printRec(int i,int j) {
		if(i < 1 ) {
			return;
		}		
		if(j<1) {
			System.out.println();
			printRec(i-1,i-1);
			return;
		}
		System.out.print(j+ " ");
		printRec(i,j-1);
	}
	
	public static void printRecLow(int i,int j, int n) {
		if(i>n) {
			return;
		}
		if(j > i) {
			System.out.println();
			printRecLow(i+1,1,n);
			return;
		}
		System.out.print(j+" ");
		printRecLow(i,j+1,n);
	}
	
	public static void main(String args[]) {
		//print(5);
		//printRec(5,5);
		printRecLow(1,1,5);
	}
}
