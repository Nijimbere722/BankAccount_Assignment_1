// Represents a simple bank account that supports deposits, withdrawals, monthly maintenance, and transfers.
public class BankAccount {
    private AccountType accountType;
    private String accountId;
    private double balance;
    private int numWithdrawals;
    private boolean inTheRed;
    private double minBalance;
    private double interestRate;
    private double maintenanceFee;
    private int withdrawalLimit;

    // Constants for All BankAccount Objects
    private static final double SAVING_ACCT_INTEREST_RATE = 0.05;
    private static final double CURRENT_ACCT_MAINTENANCE_FEE = 10.00;
    private static final int SAVING_WITHDRAWAL_LIMIT = 2;
    private static final double SAVING_MIN_BALANCE = 100.0;
    private static final double CURRENT_MIN_BALANCE = 50.0;

    // Constructor 1, Creates account with type and ID
    public BankAccount(AccountType type, String id) {
        this.accountType = type;
        this.accountId = id;
        this.balance = 0.0;
        this.numWithdrawals = 0;

        // Checking type of account
        if (type == AccountType.SAVINGS) {
            this.minBalance = SAVING_MIN_BALANCE;
            this.interestRate = SAVING_ACCT_INTEREST_RATE;
            this.maintenanceFee = 0;
            this.withdrawalLimit = SAVING_WITHDRAWAL_LIMIT;
        } else {
            this.minBalance = CURRENT_MIN_BALANCE;
            this.interestRate = 0;
            this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
            this.withdrawalLimit = -1; // -1 means no limit
        }

        this.inTheRed = (balance < minBalance);
    }

    //  Constructor 2,  account with type, ID, and opening balance
    public BankAccount(AccountType type, String id, double openingBalance) {
        this(type, id);
        this.balance = openingBalance;
        this.inTheRed = (balance < minBalance);
    }

    // Getter Methods
    public double getBalance() { return balance; }
    public AccountType getAccountType() { return accountType; }
    public String getAccountId() { return accountId; }
    public double getMinBalance() { return minBalance; }

    // Withdraw Method
    public boolean withdraw(double amount) {
        if (withdrawalLimit != -1 && numWithdrawals >= withdrawalLimit) {
            System.out.println("Sorry, could not perform withdrawal because Withdrawal limit exceeded.");
            return false;
        }

        if (inTheRed) {
            System.out.println("Sorry, could not perform withdrawal because Account is in the red.");
            return false;
        }

        if ((balance - amount) < minBalance) {
            System.out.println("Sorry, could not perform withdrawal because you have Insufficient balance.");
            return false;
        }

        balance -= amount;
        numWithdrawals++;
        inTheRed = (balance < minBalance);
        System.out.println("Withdrawal successful. New balance: " + balance);
        return true;
    }

    // Deposit Method
    public void deposit(double amount) {
        balance += amount;
        inTheRed = (balance < minBalance);
        System.out.println("Deposit successful. New balance: " + balance);
    }

    // Monthly Maintenance Method
    public void monthlyMaintenance() {
        double earnedInterest = balance * (interestRate / 12.0);
        balance += earnedInterest;
        balance -= maintenanceFee;

        System.out.println("Interest earned: " + earnedInterest);
        System.out.println("Maintenance fee: " + maintenanceFee);
        System.out.println("Current balance is: " + balance);

        inTheRed = (balance < minBalance);
        numWithdrawals = 0;

        if (inTheRed) {
            System.out.println("Your account is in RED!");
        }
    }

    // Transfer Method
    // This method transfers money between this account and another account.
    public boolean transfer(boolean transferTo, BankAccount otherAccount, double amount) {

        if (transferTo) {
            // Transfer money from this account to the other account
            if (this.withdraw(amount)) {
                otherAccount.deposit(amount);
                System.out.println("Transfer successful: " + amount + " transferred to account " + otherAccount.getAccountId());
                return true;
            } else {
                System.out.println("Transfer failed. Could not withdraw from this account.");
                return false;
            }

        } else {
            // Transfer money from the other account to this account
            if (otherAccount.withdraw(amount)) {
                this.deposit(amount);
                System.out.println("Transfer successful: " + amount + " received from account " + otherAccount.getAccountId());
                return true;
            } else {
                System.out.println("Transfer failed. Could not withdraw from the other account.");
                return false;
            }
        }
    }
}








































