/**
 * BankAccount asks:
 * 1) Write a program to simulate a bank account.
 * 2) Create a no-arg constructor for the monthly rate and set all other variables to 0.
 * 3) Create methods for subtracting the amount of a withdraw, adding the amnount of a deposit, and addint the amount of monthly interest to the balance.
 *
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 10/19/2025
 */
public class BankAccount{
    // instance variables - replace the example below with your own
    private double balance;
    private double deposit;
    private double withdraw;
    private double interest;
    private double monthlyIntRate;

    /**
     * This constructor sets the starting balance, deposit, withdraw, and interest at 0.0, and monthly interest rate at 4.4% divided by annual interest.
     */
    public BankAccount(){
        // initialise instance variables
        balance = 0.0;
        deposit = 0.0;
        withdraw = 0.0;
        interest = 0.0;
        monthlyIntRate = 0.044/12;
    }

    /**
     * This constructor sets balance to int and interest rate to double.
     * @param inBalance The bank account's balance set to int.
     * @param intRate The interest rate set to double.
     */
    public BankAccount(int inBalance, double intRate){
        balance = inBalance;
        monthlyIntRate = (intRate/100)/12;
    }
    
    /**
     * This constructor sets balance to double and interest rate to double.
     * @param inBalance The bank account's balance set to double.
     * @param intRate The interest rate set to double.
     */
    public BankAccount(double inBalance, double intRate){
        balance = inBalance;
        monthlyIntRate = (intRate/100)/12;
    }
    
    /**
     * This constructor adds the deposit and sets it as double.
     * @param makeDeposit The bank account's deposit is added and set as double.
     */
    public void makeDeposit(double add){
        if(add>0){
            balance += add;
            deposit += add;
        }
    }
    
    /**
     * This constructor adds the deposit and sets it as int.
     * @param makeDeposit The bank account's deposit is added and set as int.
     */
    public void makeDeposit(int add){
        makeDeposit((double) add);
    }
    
    /**
     * This constructor subtracts withdraw and sets it as double.
     * @param makeWithdraw The bank account's withdraw is subtracted and set as double.
     */
    public void makeWithdraw(double sub){
        if(sub>0){
            balance -= sub;
            withdraw += sub;
        }
    }
    
    /**
     * This constructor subtracts withdraw and sets it as int.
     * @param makeWithdraw The bank account's withdraw is subtracted and set as int.
     */
    public void makeWithdraw(int sub){
        makeWithdraw((double) sub);
    }
    
    /**
     * This constructor sets interest to calculate.
     * @param calcInterest The bank account's interest is calculated.
     */
    public void calcInterest(){
        if(balance>0){
            double totalInterest = balance*monthlyIntRate;
            balance += totalInterest;
            interest += totalInterest;
        }
    }
    
    /**
     * This constructor gets the balance as double.
     * @return getBalance The bank account's balance is double.
     */
    public double getBalance(){
        return balance;
    }
    
    /**
     * This constructor gets the deposit as double.
     * @return getDeposit The bank account's deposit is double.
     */
    public double getDeposit(){
        return deposit;
    }
    
    /**
     * This constructor gets the withdraw as double.
     * @return getWithdraw The bank account's withdraw is double.
     */
    public double getWithdraw(){
        return withdraw;
    }
    
    /**
     * This constructor gets the interest as double.
     * @return getInterest The bank account's interest is double.
     */
    public double getInterest(){
        return interest;
    }
}        