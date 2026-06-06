package AbstractClass;

public abstract class C_02_ITDepartement implements C_01_Employee{
	public abstract void dept();

	public abstract void salary();
	@Override
	public void Setup() {
		System.out.println("Setup: Lenovo Desktop and Addtional number");

	}
	@Override
	public void support() {
	System.out.println("Support: ReliSource IT, Helpdesk");
}
}

