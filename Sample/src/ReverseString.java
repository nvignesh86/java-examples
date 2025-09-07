import java.util.Scanner;

public class ReverseString {

	public static void main(String args[])
	{
		System.out.println("Ënter string");
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		StringBuilder sb = new StringBuilder(str);
		System.out.println("Result "+sb.reverse());
		char[] sch = str.toCharArray();
		char[] revch = new char[sch.length];
	
		for(int i = sch.length-1,j=0;i>=0;i--,j++)
		{
			System.out.println("character array "+sch[i]);
			System.out.println("rev character array "+revch[j]);
			revch[j]= sch[i];
		}
		for(int i =0;i<revch.length;i++)
		{
			System.out.println("REv result "+revch[i]);
		}
		String revstr = new String(revch);
		System.out.println("reverse char array "+revstr);
		
		int count =0;
		for(int i=0; i<=sch.length/2;i++)
		{
			if(sch[i]!=sch[sch.length-1-i])
			{
				count++;
				break;
			}
		}
		if(count==0)
			System.out.println(str+" is palindrome");
		else
			System.out.println(str+" is not palindrome");

	}
}
