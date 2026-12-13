interface DepositOnlyAccount {
    void deposit(double amount);
}

interface WithdrawableAccount extends DepositOnlyAccount {
    void withdraw(double amount);
}

class SavingAccount implements WithdrawableAccount {
    private double balance = 1000.0;

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $" + amount + " into Savings. Balance: $" + balance);
    }

    @Override
    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Withdrew $" + amount + " from Savings. Balance: $" + balance);
    }
}

class CurrentAccount implements WithdrawableAccount {
    private double balance = 2000.0;

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $" + amount + " into Current. Balance: $" + balance);
    }

    @Override
    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Withdrew $" + amount + " from Current. Balance: $" + balance);
    }
}

class FixedTermAccount implements DepositOnlyAccount {
    private double balance = 5000.0;

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $" + amount + " into Fixed Term. Balance: $" + balance);
    }
}

public class LSPFollowed {
    public static void main(String[] args) {
        DepositOnlyAccount[] accounts = {
            new SavingAccount(),
            new CurrentAccount(),
            new FixedTermAccount()
        };

        System.out.println("Processing accounts with segregated interfaces (Right Fix):");
        for (DepositOnlyAccount acc : accounts) {
            acc.deposit(100.0);
            
            // Safe checking: only withdraw if the account supports withdrawal
            if (acc instanceof WithdrawableAccount) {
                ((WithdrawableAccount) acc).withdraw(50.0);
            } else {
                System.out.println("Fixed Term account does not support withdrawal.");
            }
        }
    }
}
