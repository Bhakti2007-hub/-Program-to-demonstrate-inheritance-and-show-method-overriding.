class Birds
{
	public void voice()
	{
		System.out.println("Voice of birds");
	}
}
class Parrot extends Birds
{
	public void voice()
	{
		System.out.println("Mithu Mithu");
	}
}
public class Overriding
{
	public static void main(String args[])
	{
		Parrot p=new Parrot();
		p.voice();
		
	}
}
