package superKeyword;

public class MethodChild extends MethodParent{

	public static void main(String[] args) {
		MethodChild obj = new MethodChild();
		obj.display();

	}
	public void display() {
		super.display();
		System.out.println("child class");
	}

}
