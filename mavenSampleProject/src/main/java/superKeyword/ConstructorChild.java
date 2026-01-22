package superKeyword;

public class ConstructorChild extends ConstructorParent{

	public static void main(String[] args) {
		
		ConstructorChild obj = new ConstructorChild(30,40);
	}
	
	public ConstructorChild(int x,int y) {
		
		super(10,20);  //parent
		System.out.println(x+y);
	}

}
