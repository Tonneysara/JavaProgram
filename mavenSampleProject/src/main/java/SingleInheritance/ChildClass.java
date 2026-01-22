package SingleInheritance;

public class ChildClass extends ParentClass {

	void dispaly1() {
		System.out.println("child class");
	}
	public static void main(String[] args) {
	
		ChildClass obj = new ChildClass();
		obj.dispaly1();
		obj.dispaly();
	}

}
