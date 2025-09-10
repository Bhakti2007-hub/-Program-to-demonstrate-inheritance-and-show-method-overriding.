//20-aug-2025
interface school
{
	public void methodA();
	
}
interface college
{
	public void methodB();
}
class Students implements school,college
{
	public void methodA()
	{
		System.out.println("Inside methodA");
	}
	public void methodB()
	{
		System.out.println("Inside methodB");
	}
}
public class INTERFACE
{
	public static void main(String args[])
	{
		Students s=new Students();
		s.methodA();
		s.methodB();
	}
}