
public class Solution {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			int A = 130;
				String s = String.valueOf(A);
				int mid = s.length()/2;
				if(s.length() % 2 == 1) {mid+=1;}
				String result = "";
				String first = s.substring(0,mid);
				String second  = s.substring(mid, s.length());
				second = new StringBuilder(second).reverse().toString();
				for(int i=0;i<mid;i++) {
					result += first.charAt(i);
					if(i < second.length()) {
						result += second.charAt(i);
					}
				}
				System.out.println(s);
	}

}
