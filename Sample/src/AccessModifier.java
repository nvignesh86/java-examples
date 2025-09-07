class AccessModifierNew{
	private int a = 10;
	protected int b = 12;
}


public class AccessModifier {
	public static void main(String args[]) {
		
		AccessModifierNew ob = new AccessModifierNew();
		System.out.println(ob.b);	
	}
}
