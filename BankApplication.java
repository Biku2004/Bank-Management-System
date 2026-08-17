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

        bank.displayBankDetails();
        bank.displayUserDetails();
        bank.displayAccountDetails();
        bank.createAccountSummary();


        boolean result = bank.hasMinimumBalance(minimumBalance);
        if(result){
            System.out.println("Minimum balance is maintained");
        }
        else{
            System.out.println("Minimum balance is not maintained");
        }



        sc.close();

    }
}
