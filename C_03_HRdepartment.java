package AbstractClass;

public class C_03_HRdepartment extends C_02_ITDepartement{
	@Override
	public void dept() {
	System.out.println("Department is here");
}
	@Override
	public void salary() {
	System.out.println("Salary is here");
}
public static void main(String args[]) {
	C_03_HRdepartment obj = new C_03_HRdepartment();
	obj.dept();
	obj.salary();
	obj.Setup();
	obj.support();
}
}

