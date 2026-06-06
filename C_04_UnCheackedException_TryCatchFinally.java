package ExceptionHandling;

public class C_04_UnCheackedException_TryCatchFinally {

	public static void main(String[] args) {
		 
			System.out.println("program Stared");
			try {
				int x = 10/0;
				System.out.println("Division result is");
			}
			catch(ArithmeticException e) {
				System.out.println("Something went wrong. please cheack the exception" + e.getMessage());
			}
			finally {
			System.out.println("This is finally block");
			// TODO Auto-generated method stub

		}

	}
		// TODO Auto-generated method stub

	}

