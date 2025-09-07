import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class ParagraphString {

	public static void main(String args[])
	{
	//	String para= "A recursive function is a function that calls itself during its execution. The process may repeat several times, outputting the result and the end of each iteration.";
		String para = "betty bought butter but the butter was bitter so she bought better butter but the better butter is bitter than bitter butter";
		String[] parr = para.split(" ");
		
		HashMap<String,Integer> hmap = new HashMap<String,Integer>();
		for(int i=0;i<parr.length;i++)
		{
			if(hmap.containsKey(parr[i]))
			{
				hmap.put(parr[i],hmap.get(parr[i]) +1);
			}
			else
			{
				hmap.put(parr[i],1);
			}
		}
	/*	Set set = hmap.entrySet();
		Iterator iter = set.iterator();
		System.out.println("String       Number of occurences");
		while(iter.hasNext())
		{
			Map.Entry mapentry = (Map.Entry) iter.next();
			
			System.out.print(mapentry.getKey()+"   ");
			System.out.println(mapentry.getValue());
			
			
			//System.out.println(set.);
		}
*/
		hmap.forEach((k,v) -> 
		{
			System.out.println(k+" "+v);
		});
	}
}
 