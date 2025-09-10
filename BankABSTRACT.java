import java.util.*;
abstract class BankAccount
{
	public abstract void deposite();
	public abstract void withdrawl();
	public abstract void getBalance();
	public void getDetails()
	{
		System.out.println("Name:Bhakti");
		System.out.println("AccountNumber:0124UITF1016");
	}
}
class Saving extends BankAccount
{	
	public void deposite()
	{
		System.out.println("30000");
		
	}
	public void withdrawl()
	{
		System.out.println("500000");
	}
	public void getBalance()
	{
		System.out.println("10000000");
	}

}
class Current extends BankAccount
{	public void deposite()
	{
		System.out.println("30000");
		
	}
	public void withdrawl()
	{
		System.out.println("500000");
	}
	public void getBalance()
	{
		System.out.println("10000000");
	}

}
public class BankABSTRACT
{
	public static void main(String args[])
	{
		Current c=new Current();
		System.out.println("*****CURRENT ACCOUNT*****");
		c.getDetails();
		c.deposite();
		c.withdrawl();
		c.getBalance();
		Saving s=new Saving();
		System.out.println("*****SAVING ACCOUNT*****");
		s.getDetails();
		s.deposite();
		s.withdrawl();
		s.getBalance();

	}
}