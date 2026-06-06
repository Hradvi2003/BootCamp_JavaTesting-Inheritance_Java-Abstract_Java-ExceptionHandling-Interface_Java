package ExceptionHandling;

public class C_03_UnCheackedException_TryCatch {

	public static void main(String[] args) {
		System.out.println("program Stared");
		try {
			int x = 10/0;
			System.out.println("Division result is");
		}
		catch(ArithmeticException e) {
			System.out.println("Something went wrong. please cheack the exception" + e.getMessage());
		}
		System.out.println("program ends ");
		// TODO Auto-generated method stub

	}

}
