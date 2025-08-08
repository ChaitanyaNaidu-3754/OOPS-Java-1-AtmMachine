import java.util.Scanner;


class ATM {
    float Balance;
    int PIN = 3754;

   

    public void checkpin() {
        System.out.println("Enter your PIN:");
        Scanner sc = new Scanner(System.in);
        int enteredpin =sc.nextInt();
        if (enteredpin == PIN) {
            menu();
        } else {
            System.out.println("Incorrect PIN. Please try again.");
        }
    }

    public void menu() {
        System.out.println("Welcome to the ATM Machine! Enter your choice:");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. Exit");
        
        Scanner sc = new Scanner(System.in);
        int opt = sc.nextInt(); 

        if (opt == 1) {
            checkBalance();
        } else if (opt == 2) {
            withdrawMoney();
        } else if (opt == 3) {
            depositMoney();
        } else if (opt == 4) {
            return;
        } else {
            System.out.println("Invalid option. Please try again.");
        }
    }


    public void checkBalance() {
        System.out.println("Your current balance is: " + Balance);
        menu();
    }

    public void withdrawMoney() {
        System.out.println("Enter the amount to withdraw:");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();
        if (amount <= Balance) {
            Balance -= amount;
            System.out.println("Withdrawal successful! New balance: " + Balance);
        } else {
            System.out.println("Insufficient funds.");
        }
        menu();
    }


    public void depositMoney() {
        System.out.println("Enter the amount to deposit:");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();
        Balance += amount;
        System.out.println("Deposit successful! New balance: " + Balance);
        menu();
    }
        

}


public class AtmMachine{
    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.checkpin();
    }
}