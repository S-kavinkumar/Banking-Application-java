import java.util.Scanner;

public class Banking_Application {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long[] account_no = {1532L, 2680L, 7351L, 4029L};
        long[] password_no = {8476L, 9758L, 4126L, 7412L};
        float[] account_balance = {4765f, 3802f, 7318f, 5970f};

        System.out.println("WELCOME TO THE BANKING APPLICATION");
        System.out.print("Enter your account number: ");
        long u_account = scanner.nextLong();
        System.out.print("Enter your account password: ");
        long u_pass = scanner.nextLong();

        int index = -1;
        for (int i = 0; i < account_no.length; i++) {
            if (u_account == account_no[i] && u_pass == password_no[i]) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Login successful");

            int choice;
            do {
                System.out.println("\nChoose an option:");
                System.out.println("1. Deposit");
                System.out.println("2. Withdrawal");
                System.out.println("3. Check Balance");
                System.out.println("4. Loan Offers");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter the amount to deposit: ");
                        float deposit = scanner.nextFloat();
                        account_balance[index] += deposit;
                        System.out.println("Amount deposited successfully.");
                        System.out.println("Your current balance is: " + account_balance[index]);
                        break;

                    case 2:
                        System.out.print("Enter the amount to withdraw: ");
                        float withdraw = scanner.nextFloat();
                        if (withdraw > account_balance[index]) {
                            System.out.println("Insufficient balance!");
                        } else {
                            account_balance[index] -= withdraw;
                            System.out.println("Amount withdrawn successfully.");
                            System.out.println("Your current balance is: " + account_balance[index]);
                        }
                        break;

                    case 3:
                        System.out.println("Your current balance is: " + account_balance[index]);
                        break;

                    case 4:
                        System.out.print("Enter the type of loan you want to apply for: ");
                        scanner.nextLine(); // consume newline
                        String user_loan = scanner.nextLine();
                        System.out.println("Thank you for your response. Our team will reach out to you as soon as possible.");
                        break;

                    case 0:
                        System.out.println("Thank you for using our banking application. Goodbye!");
                        break;

                    default:
                        System.out.println("Please enter a valid number in the range 0–4.");
                }
            } while (choice != 0);

        } else {
            System.out.println("Login failed! Please check your account number and password.");
        }

        scanner.close();
    }
}