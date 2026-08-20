import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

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



        Bank bank = new Bank(bankName, userId, userName, accountNumber, accountType, openingBalance);

        System.out.println("Select From the menu : ");
        int choice = sc.nextInt();
        do {
            System.out.println(
                """
                    1. Display complete details
                    2. Deposit Amount
                    3. Withdraw Amount
                    4. Check Balance
                    5. Display Account Summary
                    6. Check Minimum Balance
                    0. Exit
    
                """
            );

            switch (choice) {
                case 1 :
                    bank.displayBankDetails();
                    bank.displayUserDetails();
                    bank.displayAccountDetails();
                    
                    break;
                case 2:
                    int depositAmount = 0;
                    boolean result = bank.deposit(depositAmount);
                    
                    if(result){
                        System.out.println("Deposit Succeeded");
                    }
                    else{
                        System.out.println("Deposit Failed");
                    }
                    break;
                    
                case 3:
                    System.out.println("Enter the widthdraw Amount: ");
                    
                    int withdrawAmount = sc.nextInt();
                    boolean withdrawResult = bank.withdraw(withdrawAmount);
            
                    if(withdrawResult){
                        System.out.println("Withdraw Successfull");
                    }
                    else{
                        System.out.println("Withdraw Failed");
                    }
                    System.out.println("Latest Balance : " + openingBalance);

                    break;

                case 4 : 
                    double balance = bank.checkBalance();

                    System.out.println("Balance is : " + balance);

                    break;
                
                case 5 : 

                        bank.createAccountSummary();
                    
                
                case 6 : 

                    boolean minBalance = bank.hasMinimumBalance(minimumBalance);
                    if(minBalance){
                        System.out.println("Minimum balance is maintained");
                    }
                    else{
                        System.out.println("Minimum balance is not maintained");
                    }

                    break;
                
                case 0:


                default:
                    break;
            }
            
        } while (choice != 0);
        // Creating Menu
        
        
        
        
        
        







        sc.close();

    }
}
