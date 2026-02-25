package Annotations;



public class Main {
	public static void main(String[] args) {
		A b = new A();
		b.show();
	}
	

}
class A{
	
//	void show() {
//	    System.out.println("A annotation Example");
//	}
	// Javadoc comment follows
	/*
	 * @deprecated
	 * this is deprecated testing example...
	 */
	@Deprecated
	void show() {
	    System.out.println("Hii");
	}
}
//class B extends A{
//////	@Override
//////	void show() {
//////		System.out.println("B annotation Example");
//////	}
////	
//	
//}
