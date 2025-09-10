abstract class Player
{
	public abstract void fitness();//abstract method
	public void country()//non abstract method
	{
		System.out.println("INDIA");
	}
}
class Bowler extends Player
{
	//here we implements the abstract method
	public void fitness()
	{
		System.out.println("Fintness is GOOD!!!");
	}
}
public class ABSTRACT
{
	public static void main(String args[])
	{
		Bowler b=new Bowler();
		b.fitness();
		b.country();
	}
}