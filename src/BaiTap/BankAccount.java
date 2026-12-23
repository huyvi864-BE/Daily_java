package BaiTap;
import java.util.Scanner;
public class BankAccount {
    private String AccountNumber;
    private String Name;
    private double Balance;

    BankAccount(String AccountNumber, String Name, double Balance){
        this.AccountNumber = AccountNumber;
        this.Name = Name;
        this.Balance = Math.max(0, Balance);
    }

    public String getAccountNumber(){
        return AccountNumber;
    }
    public String getName(){
        return Name;
    }
    public double getBalance(){
        return Balance;
    }
    public void setAccountNumber(String AccountNumber){
        this.AccountNumber = AccountNumber;
    }
    public void setName(String Name){
        this.Name = Name;
    }
    public void setBalance(double Balance){
        this.Balance = Math.max(0, Balance);
    }
    public void deposit(double amount){
        try {
            if (amount < 0) {
                throw new IllegalArgumentException("gửi tiền không hợp lệ");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }
        if (amount > 0){
            Balance += amount;
        }
    }
    public void withdraw(double amount){
        try {
            if (amount < 0) {
                throw new IllegalArgumentException("rút tiền không hợp lệ");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }
        if (amount > 0 && amount <= Balance){
            Balance -= amount;
        }
    }
    public void transfer(BankAccount other, double amount){
        try{
            if(amount < 0){
                throw new  IllegalArgumentException("giao dịch không hợp lệ");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }
        if (amount > 0 && amount <= Balance){
            this.withdraw(amount);
            other.deposit(amount);
        }
    }

    public void showInfo(){
        System.out.printf("STK:%s Tên: %s số dư: %.0f\n", AccountNumber, Name, Balance);
    }
    public void showInfo(String AccountNumber, String Name, double Balance){
        System.out.printf("STK:%s Tên: %s số dư: %.0f\n", AccountNumber, Name, Balance);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String AccountNumber1 = sc.nextLine();
        String Name1 = sc.nextLine();
        double Balance1 = sc.nextDouble();
        sc.nextLine();
        String AccountNumber2 = sc.nextLine();
        String Name2 = sc.nextLine();
        double Balance2 = sc.nextDouble();
        BankAccount account1 = new BankAccount(AccountNumber1, Name1, Balance1);
        BankAccount account2 = new BankAccount(AccountNumber2, Name2, Balance2);
        account1.showInfo();
        account2.showInfo();
    }
}
