
 class A1{
	int add(int i, int j) {
		return i + j;
	}
}
public class B1 extends A1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			badMethod();
			System.out.println("A");
		}
		catch(Exception e) {
			System.out.println("B");
		}
		finally {
			System.out.println("C");
		}
		System.out.println("D");
	}
	public static void badMethod() {
		
	}
}
