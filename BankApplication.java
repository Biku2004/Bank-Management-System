import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("How many accounts are to be created: ");
        int numberOfAccounts = sc.nextInt();

        Bank[] bankAccounts = new Bank[numberOfAccounts];


        for(int i=0; i<bankAccounts.length; i++){

            System.out.println("\nEnter details for Account " + (i + 1) + ":");
            sc.nextLine();

    
            System.out.println("Enter Bank Name: (String)");
            String bankName = sc.nextLine();

            System.out.println("Enter userId: (int)");
            int userId = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter user name: (String)");
            String userName = sc.nextLine();
            
            System.out.println("Enter account Number: (long)");
            long accountNumber = sc.nextLong();
            sc.nextLine();

            System.out.println("Enter Account Type:(String) ");
            String accountType = sc.nextLine();

            System.out.println("Enter Opening Balance:(double)");
            double openingBalance = sc.nextDouble();
            
            System.out.println("Enter minimum balance: ");
            double minimumBalance = sc.nextDouble();

            bankAccounts[i] = new Bank(bankName, userId, userName, accountNumber, accountType, openingBalance);
        }


        System.out.println("Select From the menu : ");
        int choice = sc.nextInt();
        do {
            System.out.println(
                """
                
                1. Display All Account Details
                2. Deposit Amount
                3. Withdraw Amount
                4. Check Balance
                5. Display Account Summary
                6. Check Minimum Balance
                0. Exit
                """
            );

            System.out.println("Select From the menu: ");
            choice = sc.nextInt();

            if (choice == 1) {
                for (int i = 0; i < bankAccounts.length; i++) {
                    System.out.println("--- Account " + (i + 1) + " Details ---");
                    bankAccounts[i].displayCompleteDetails();
                }
                continue;
            }
            if (choice >= 2 && choice <= 6) {
                System.out.println("Enter Account Number: ");
                long selectedAccountNumber = sc.nextLong();

                Bank selectedAccount = null;
                for (int i = 0; i < bankAccounts.length; i++) {
                    if (bankAccounts[i].matchesAccountNumber(selectedAccountNumber)) {
                        selectedAccount = bankAccounts[i];
                        break;
                    }
                }

                if (selectedAccount == null) {
                    System.out.println("Account not found.");
                    continue;
                }

                switch (choice) {
                    case 2:
                        System.out.println("Enter Deposit Amount: ");
                        double depositAmount = sc.nextDouble();
                        boolean depositResult = selectedAccount.deposit(depositAmount);

                        if (depositResult) {
                            System.out.println("Deposit Succeeded");
                        }
                        else {
                            System.out.println("Deposit Failed");
                        }
                        System.out.println("Updated Balance: " + selectedAccount.checkBalance());

                        break;

                    case 3:
                        System.out.println("Enter Withdrawal Amount: ");
                        double withdrawAmount = sc.nextDouble();
                        boolean withdrawResult = selectedAccount.withdraw(withdrawAmount);

                        if (withdrawResult) {
                            System.out.println("Withdrawal Succeeded");
                            System.out.println("Updated Balance: " + selectedAccount.checkBalance());
                        }
                        else {
                            System.out.println("Withdrawal Failed");
                        }

                        break;

                    case 4:
                        System.out.println("Current Balance: " + selectedAccount.checkBalance());
                        break;

                    case 5:
                        String summary = selectedAccount.createAccountSummary();
                        System.out.println(summary);
                        break;

                    case 6:
                        System.out.println("Enter Minimum Balance required: ");
                        double minimumBalance = sc.nextDouble();
                        boolean hasMin = selectedAccount.hasMinimumBalance(minimumBalance);

                        if (hasMin) {
                            System.out.println("Minimum balance is maintained.");
                        } 
                        else {
                            System.out.println("Minimum balance is not maintained.");
                        }

                        break;
                }
            }
            else if (choice == 0) {

                System.out.println("Thank you for using the Banking Application. Goodbye!");
            }

        } while (choice != 0);
        
        sc.close();

    }
}
