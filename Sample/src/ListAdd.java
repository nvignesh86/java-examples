import java.util.LinkedList;
import java.util.List;

public class ListAdd {
	public static void main(String args[]) {
		List<Integer> l = new LinkedList<>();
		l.add(12);
		l.add(20);
		l.add(30);
		l.add(17);
		l.add(l.indexOf(30)+1,15);
		l.forEach(System.out::println);
	} 
}
