import java.util.Scanner;
public class scenario2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        BankAccount account1= new BankAccount(101,1000);
        BankAccount account2=new BankAccount(102,500);
        int selection=-1;
        float money;
        String answer;
        do {
            System.out.println("Bank Menu");
           System.out.println("1 → Deposit");
           System.out.println("2 → Withdraw");
           System.out.println("3 → Account Details");
           System.out.println("4 → Exit");
           System.out.print("Select: ");
           selection=sc.nextInt();
           switch (selection){
               case 1:

                   System.out.print("Enter the amount of money you want to deposit: ");
                   money=sc.nextFloat();
                   account1.deposit(money);
                   break;
               case 2:
                   System.out.print("Enter the amount of money you want to withdraw: ");
                   money=sc.nextFloat();
                   if(account1.getBalance()>money) {
                       account1.withdraw(money);
                   }
                   else{
                       System.out.println("Balance is not enough. Do you want to loan money?");
                       answer=sc.nextLine();  answer=sc.nextLine();
                       if(answer.equals("Y")){
                           account1.withdraw(money);

                       }
                       else{
                           System.out.println("Insufficent balance!");
                       }

                   }
                   break;
               case 3:
                   account1.accountDetails();
                   break;
               default:System.out.println("PLease enter a number from 1-4.");


           }
        }
        while(selection!=4);
    }

}
