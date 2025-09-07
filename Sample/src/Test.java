
class A{
	public void printName() {
		System.out.println("Value-A");
	}
}


class B extends A{
	public void printName() {
		System.out.println("Value-B");
	}
}

class C extends A{
	public void printName() {
		System.out.println("Value-C");
	}
}


public class Test {
	public static void main(String args[]) {
		B b = new B();
		C c= new C();
		//b = (A)c;
		newPrint(c);
	}
	
	public static void newPrint(A a) {
		a.printName();
	}
}
