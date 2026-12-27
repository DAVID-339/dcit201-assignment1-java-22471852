/*
 * Name: David Addo
 * Student ID: 22471852
 * Question: 1 - Encapsulation
 */

public class WalletTest {

    public static void main(String[] args) {


        MoMoWallet wallet1 =
                new MoMoWallet("David Addo", "0241234567", "1234");

        MoMoWallet wallet2 =
                new MoMoWallet("John Mensah", "0557654321", "5678");

        System.out.println("===== MOBILE MONEY WALLET TESTS =====");

     
        System.out.println("\nTest 1: Valid deposit");
        System.out.println("Result: " + wallet1.deposit(6000));

 
        System.out.println("\nTest 2: Invalid deposit");
        System.out.println("Result: " + wallet1.deposit(-100));


        System.out.println("\nTest 3: Withdrawal with wrong PIN");
        System.out.println("Result: " + wallet1.withdraw(500, "9999"));

    
        System.out.println("\nTest 4: Successful withdrawal");
        System.out.println("Result: " + wallet1.withdraw(500, "1234"));


        System.out.println("\nTest 5: Successful transfer");
        System.out.println("Result: " +
                wallet1.transfer(wallet2, 1000, "1234"));


        System.out.println("\nTest 6: Withdrawal larger than balance");
        System.out.println("Result: " + wallet1.withdraw(10000, "1234"));

    
        System.out.println("\nTest 7: Withdrawal exceeding daily limit");
        System.out.println("Result: " + wallet1.withdraw(4000, "1234"));

    
        System.out.println("\nTest 8: Successful PIN change");
        System.out.println("Result: " +
                wallet1.changePin("1234", "4321"));

    
        System.out.println("\nTest 9: Invalid phone number");

        try {
            MoMoWallet invalidWallet =
                    new MoMoWallet("Test User", "12345", "1234");

            System.out.println("Wallet created: " + invalidWallet);

        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

  
        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\n===== TRANSACTION COUNTS =====");

        System.out.println("David's transactions: "
                + wallet1.getTransactionCount());

        System.out.println("John's transactions: "
                + wallet2.getTransactionCount());
    }
}
