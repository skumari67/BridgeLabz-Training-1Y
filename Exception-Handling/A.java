
class InsufficientBalanceException extends Exception {}

class Bank {
    double balance = 1000;

    void withdraw(double amt) throws InsufficientBalanceException {
        if (amt < 0) throw new IllegalArgumentException();
        if (amt > balance) throw new InsufficientBalanceException();

        balance -= amt;
        System.out.println("Withdrawal successful, new balance: " + balance);
    }
}

class A {
    public static void main(String[] args) {
        Bank b = new Bank();

        try {
            b.withdraw(1500); // change value to test
        } catch (InsufficientBalanceException e) {
            System.out.println("Insufficient balance!");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid amount!");
        }
    }
}