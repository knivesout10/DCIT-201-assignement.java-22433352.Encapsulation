public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        show("Valid deposit of 8000", ama.deposit(8000));
        show("Invalid deposit of -50", ama.deposit(-50));
        show("Withdraw 100 with wrong PIN", ama.withdraw(100, "0000"));
        show("Withdraw 300 with correct PIN", ama.withdraw(300, "1234"));
        show("Transfer 200 from Ama to Kofi", ama.transfer(kofi, 200, "1234"));
        show("Kofi withdraws 1000 (more than balance)", kofi.withdraw(1000, "5678"));
        // Ama has already used 500 of the 5000 limit
        show("Ama withdraws 4600 (breaks daily limit)", ama.withdraw(4600, "1234"));
        show("Change Ama's PIN", ama.changePin("1234", "4321"));
        show("Withdraw 50 with old PIN", ama.withdraw(50, "1234"));
        show("Withdraw 50 with new PIN", ama.withdraw(50, "4321"));

        try {
            new MoMoWallet("Yaw Owusu", "12345", "1111");
            System.out.println("Invalid phone number was NOT caught");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        System.out.println();
        System.out.println(ama);
        System.out.println("Transactions: " + ama.getTransactionCount());
        System.out.println(kofi);
        System.out.println("Transactions: " + kofi.getTransactionCount());
    }

    private static void show(String action, boolean success) {
        System.out.println(action + ": " + (success ? "SUCCESS" : "FAILED"));
    }
}