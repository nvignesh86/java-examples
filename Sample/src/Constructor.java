
public class Constructor {

	static String str;
	public void Construnctor() {
		System.out.println("In Cons");
		str = "Hello World";
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Constructor c = new Constructor();
		System.out.println(str);
	}

}
