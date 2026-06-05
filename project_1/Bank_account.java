package project_1;

	import java.util.Scanner;

	// 4. Bank Account
	class BankAccount {
	    float balance;

	    void deposit(float depositAmount) {
	        balance = balance + depositAmount;
	        System.out.println("Current Balance: " + (balance - depositAmount));
	        System.out.println("Deposit Amount: " + depositAmount);
	        System.out.println("Updated Balance: " + balance);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        BankAccount b = new BankAccount();
	        System.out.print("Enter Current Balance: ");
	        b.balance = sc.nextFloat();
	        System.out.print("Enter Deposit Amount: ");
	        float dep = sc.nextFloat();
	        sc.close();
	        b.deposit(dep);
	    }
	}


