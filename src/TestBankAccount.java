public class TestBankAccount {
    public static void main(String[] args) {
        // account to test
        BankAccount account1 = new BankAccount(AccountType.CURRENT, "A001", 200);
        BankAccount account2 = new BankAccount(AccountType.SAVINGS, "S002", 500);
        // Test to withdrawal from account
        account1.withdraw(100);
        account2.withdraw(50);

        // testing deposits
        account1.deposit(50);
        account2.deposit(30);

        // testing Monthly maintenance
        account1.monthlyMaintenance();
        account2.monthlyMaintenance();
        System.out.println("Testing Transfer");
        account2.transfer(true, account1, 50);
    }
    }


