import java.util.ArrayList;

public class IndexList {
	public static void main(String a[]) {
		int[] A = {1,4,-1,3,2};
		ArrayList res = new ArrayList<>();
		formList(res,0,A);
		System.out.println(res.size());
	}
	
	public static void formList(ArrayList<Integer> res,int index, int[] A) {		
		res.add(A[index]);
		if(A[index]!=-1) {
			formList(res,A[index],A);
		}
	}
}
