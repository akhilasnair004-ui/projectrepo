package arrayandstring;

public class BankAccount
{
   int accountnumber;
   String holdername;
   double balance;
   public BankAccount(int accountnumber,String holdername,double balance)
   {
	   this.accountnumber=accountnumber;
	   this.holdername=holdername;
	   this.balance=balance;
	 
   }
	public void display()
	{
		System.out.println("Account Number="+accountnumber);
		System.out.println("Holder Name="+holdername);
		System.out.println("Balance="+balance);
	}
	
	public static void main(String[] args)
	{
	BankAccount account=new BankAccount(38678987,"Akhila",65000.78);
	account.display();
	BankAccount account1=new BankAccount(3456789,"revathy",653678.09);
	account1.display();
			
	}

}
