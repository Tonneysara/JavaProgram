package compileTimePolymorphism;

public class MethodOverloading {

	public static void main(String[] args) {
	
		MethodOverloading obj = new MethodOverloading();
		obj.display();
		System.out.println(obj.display(10,20));
		System.out.println(obj.display(10));
	}

	public void display() {
		System.out.println("polymorphism by method overloading");
	}
	
	public int display(int a, int b) {
		return a+b;
	}
	
	public boolean display(int age) {
		if(age>0) {
			return true;
		}
		return false;
		
	}
}
