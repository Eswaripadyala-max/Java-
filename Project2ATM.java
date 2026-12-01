import java.util.Scanner;

	public class Project2ATM{

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        double balance = 1000; // initial balance
	        int choice;
	        double amount;

	        System.out.println("Welcome to the ATM Machine!");

	        while (true) {
	            System.out.println("\n Select an option:");
	            System.out.println("1. Check Balance");
	            System.out.println("2. Deposit Money");
	            System.out.println("3. Withdraw Money");
	            System.out.println("4. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.println("Your current balance is: $" + balance);
	                    break;

	                case 2:
	                    System.out.print("Enter amount to deposit: $");
	                    amount = sc.nextDouble();
	                    if (amount > 0) {
	                        balance += amount;
	                        System.out.println("Deposit successful! New balance: $" + balance);
	                    } else {
	                        System.out.println("Invalid amount!");
	                    }
	                    break;

	                case 3:
	                    System.out.print("Enter amount to withdraw: $");
	                    amount = sc.nextDouble();
	                    if (amount > 0 && amount <= balance) {
	                        balance -= amount;
	                        System.out.println("Withdrawal successful! New balance: $" + balance);
	                    } else if (amount > balance) {
	                        System.out.println("Insufficient balance!");
	                    } else {
	                        System.out.println("Invalid amount!");
	                    }
	                    break;

	                case 4:
	                    System.out.println("Thank you for using the ATM. Goodbye!");
	                    sc.close();
	                    System.exit(0);

	                default:
	                    System.out.println("Invalid choice! Please try again.");
	            }
	        }
	    }
	}



