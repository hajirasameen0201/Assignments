package weekly_assignments;

class BankAccount
{
	String accountHolder;
	double balance;
	
	
	public BankAccount(String accountHolder, double balance) 
	{
		this.accountHolder = accountHolder;
		this.balance = balance;
	}
	
	public void withdraw(double amount)
	{
		System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: " + balance);
        System.out.println("Withdrawal Amount: " + amount);
		try
		{
			if (amount > balance)
			{
				throw new Exception("Insufficient balance!");
			}
			if (amount < 0)
			{
				throw new Exception("Negative amount entered");
			}
			balance=balance-amount;
			System.out.println("Remaining balance :" + balance);
	
		}catch (Exception e)
		{
			System.out.println(e.getMessage());
		}
		finally
		{
			System.out.println("Transaction process completed");
		}
	}
}


public class Weekly_Assignment_13Nov2026_BankAccountWithdrawal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount bankAcc1 = new BankAccount("Rahul",10000);
		
		bankAcc1.withdraw(3000);
		 System.out.println();
		 
		bankAcc1.withdraw(9000);
		 System.out.println();
		 
		bankAcc1.withdraw(-100);
		 System.out.println();
		

	}
}

