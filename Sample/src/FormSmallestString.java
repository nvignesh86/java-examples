
public class FormSmallestString {
	public static void main(String[] args) {
		String s = "h";
		 char[] ch = s.toCharArray(); 
		 int index = ch.length-1;
		for(int i=0;i<ch.length-1;i++) {
			if(ch[i] > ch[i+1]) {
				index = i;
				break;
			}
		}
		System.out.println(index);
		StringBuilder sb = new StringBuilder(s);
		System.out.println(sb.deleteCharAt(index).toString());
	}
}
