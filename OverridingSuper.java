class Parent
{
	public void Property()
	{
		System.out.println("**********Father**********");
		System.out.println("");
	}
}
class Child extends Parent
{
	public void Property()
	{
		super.Property();
		System.out.println("**********Child**********");
		System.out.println("");
	}
}
public class OverridingSuper
{
	public static void main(String args[])
	{
		Child c=new Child();
		c.Property();
	}
}