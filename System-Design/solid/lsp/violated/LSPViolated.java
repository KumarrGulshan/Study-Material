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
        throw new UnsupportedOperationException("Withdrawals are not allowed on Fixed Term accounts!");
    }
}

public class LSPViolated {
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingAccount(),
            new CurrentAccount(),
            new FixedTermAccount()
        };

        System.out.println("Processing all accounts...");
        for (Account acc : accounts) {
            acc.deposit(100.0);
            try {
                acc.withdraw(50.0);
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }
}
