class InsufficientBalanceException extends RuntimeException {
    InsufficientBalanceException(String message) {
        super(message);
    }
} 

public class BalanceWithdrawal {
    public static void withdraw(int balance, int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Ivalid amount");
        } else if (amount > balance) {
            throw new InsufficientBalanceException("Not enough balance");
        } else {
            System.out.println("Withdrawl successfull");
        }
    }
    
    public static void main(String[] args) {
        try {
            withdraw(5000, 7000);
        }
        catch (InsufficientBalanceException ex) {
            System.out.println(ex.getMessage());
        }
        catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        } 
    }
}
