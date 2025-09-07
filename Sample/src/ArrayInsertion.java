import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class ArrayInsertion {

	public int[] addInArray(int arr[],int index, int value)
	{
		int resarr[] = new int[arr.length+1];
		//arr[index-1]= value;
		for(int i=0;i<index;i++)
		{
			 resarr[i]=arr[i];
			 System.out.println("res arr "+ resarr[i]);
		}
		resarr[index]=value;
		for(int i=index;i<arr.length;i++)
		{
			 resarr[i+1]=arr[i];
		}
		
		return resarr;
	}
	public ArrayList<Integer> addInList(ArrayList<Integer> alist,int index, int value)
	{
		alist.add(index, value);
		return alist;
	}/*for(i=1;i<=5;i++)
	{
		for(j=1;j<=i;j++)
		{
			System.out.print(j+" ");
		}
		System.out.println();
	}*/
	void printrevpattern(int i,int j,int n)
	{
		//int  = 1;
		if(i>n)
			return;
		if(j<=i)
		{
			System.out.print(j+" ");	
			printrevpattern(i,j+1,n);
		}
		else 
		{
			System.out.println();
			printrevpattern(i+1, 1, n);
		}
	} /*	int i,j;
	for( i=5;i>0;i--)
	{
		for( j=i;j>0;j--)
		{
			System.out.print(j+" ");
		}
		System.out.println();
	}*/
	void printpattern(int i,int j)
	{
		//int r = i, c=j;
		if(i==0)
			return;
		if(j>0) {
			System.out.print(j+" ");
			printpattern(i,j-1);
			
		}
		else
		{
		System.out.println();
		printpattern(i-1,i-1);
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayInsertion ai = new ArrayInsertion();
		Integer arr[] = {1,2,3,4,5,6,7,8};
	/*	int[] result = ai.addInArray(arr, 4, 9);
		for(int i=0;i<result.length;i++)
		{
			System.out.print(result[i]+" ");
		}*/
		
		//ArrayList alist = new ArrayList<int>(arr);
		//ArrayList<int[]> alist = (ArrayList<int[]>) Arrays.asList(arr);
		//ArrayList alist= (ArrayList)Arrays.asList(arr);
	/*	List<Integer> alist = new ArrayList<Integer>(Arrays.asList(arr));
		alist.add(3, 55);
		System.out.println(alist);
		List<Integer> llist = new LinkedList<Integer>(Arrays.asList(arr));
		llist.add(4, 33);
		System.out.println(llist);*/
	/*	int i,j;
		for( i=5;i>=1;i--)
		{
			for( j=i;j>=1;j--)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}*/
	/*	int i,j;
		for(i=1;i<=5;i++)
		{
			for(j=1;j<=i;j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}*/
		ai.printrevpattern(1, 1, 5);
		//ai.printpattern(5,5);
		}
		
	
		
}
