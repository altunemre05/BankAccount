public class BankAccount {
    private int accountID;
    private float balance;
    public BankAccount(int accountID,int balance){
        this.accountID=accountID;
        this.balance=balance;
    }
    public int getAccountID(){
        return accountID;
    }
    public float getBalance(){
        return balance;
    }
    public void setAccountID(int newAccountID){
        accountID=newAccountID;

    }
    public void setBalance(float newBalance){
        balance=newBalance;
    }
    public void accountDetails(){
        System.out.println("ID: "+accountID+" Balance: "+balance);
    }
    public void  deposit(float depositedMoney) {
        if (depositedMoney > 0) {
            balance += depositedMoney;
        }
    }
   public void withdraw(float withdrawedMoney){
        balance-=withdrawedMoney;
    }
}
