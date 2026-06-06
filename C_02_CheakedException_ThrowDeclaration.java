package ExceptionHandling;

public class C_02_CheakedException_ThrowDeclaration{
	int x = 143;

public void m1() {
	System.out.println("Value of x is: "+ x);
}

public static void main(String[] args) throws Exception {
	C_02_CheakedException_ThrowDeclaration obj = new C_02_CheakedException_ThrowDeclaration();
	obj.m1();
	Thread.sleep(1000);

}

}