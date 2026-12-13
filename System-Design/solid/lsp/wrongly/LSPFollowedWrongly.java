interface Account {
    void deposit(double amount);
    void withdraw(double amount);
}

class SavingAccount implements Account {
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

class CurrentAccount implements Account {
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

class FixedTermAccount implements Account {
    private double balance = 5000.0;

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $" + amount + " into Fixed Term. Balance: $" + balance);
    }

    @Override
    public void withdraw(double amount) {
        throw new UnsupportedOperationException("Withdrawals are not allowed!");
    }
}

public class LSPFollowedWrongly {
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingAccount(),
            new CurrentAccount(),
            new FixedTermAccount()
        };

        System.out.println("Processing accounts with 'instanceof' workaround (Wrong Fix):");
        for (Account acc : accounts) {
            acc.deposit(100.0);
            
            // Wrong Fix: Client has to know about FixedTermAccount and check instanceof
            if (!(acc instanceof FixedTermAccount)) {
                acc.withdraw(50.0);
            } else {
                System.out.println("Skipped withdrawal for Fixed Term account.");
            }
        }
    }
}
