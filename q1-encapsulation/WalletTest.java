// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 1 - Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kofi Mensah", "0559876543", "5678");

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        // Test valid deposit
        System.out.println("\n1. Valid deposit of GHS 8000:");
        System.out.println(wallet1.deposit(8000));

        // Test invalid deposit
        System.out.println("\n2. Invalid deposit of GHS 0:");
        System.out.println(wallet1.deposit(0));

        // Test withdrawal with wrong PIN
        System.out.println("\n3. Withdrawal with wrong PIN:");
        System.out.println(wallet1.withdraw(500, "9999"));

        // Test successful withdrawal
        System.out.println("\n4. Successful withdrawal of GHS 1000:");
        System.out.println(wallet1.withdraw(1000, "1234"));

        // Test transfer between wallets
        System.out.println("\n5. Transfer of GHS 500 to Kofi:");
        System.out.println(wallet1.transfer(wallet2, 500, "1234"));

        // Test withdrawal larger than balance
        System.out.println("\n6. Withdrawal larger than balance:");
        System.out.println(wallet1.withdraw(10000, "1234"));

        // Test daily withdrawal limit
        System.out.println("\n7. Withdrawal exceeding daily limit:");
        System.out.println(wallet1.withdraw(4000, "1234"));

        // Test PIN change
        System.out.println("\n8. Change PIN:");
        System.out.println(wallet1.changePin("1234", "4321"));

        // Test invalid phone number
        System.out.println("\n9. Invalid phone number:");

        try {
            wallet1 = new MoMoWallet("John", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        // Print both wallets
        System.out.println("\n===== FINAL WALLET DETAILS =====");
        System.out.println(wallet1);
        System.out.println(wallet2);

        // Print transaction counts
        System.out.println("\nAma's transactions: " + wallet1.getTransactionCount());
        System.out.println("Kofi's transactions: " + wallet2.getTransactionCount());
    }
}
