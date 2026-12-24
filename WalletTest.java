public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Asare", "0559876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(6000.00));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Withdrawal with wrong PIN: "
                + ama.withdraw(500.00, "0000"));
        System.out.println("Successful withdrawal: "
                + ama.withdraw(1000.00, "1234"));
        System.out.println("Transfer to Kwame: "
                + ama.transfer(kwame, 500.00, "1234"));
        System.out.println("Withdrawal larger than balance: "
                + ama.withdraw(5000.00, "1234"));
        System.out.println("Withdrawal exceeding daily limit: "
                + ama.withdraw(4000.00, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Withdrawal using new PIN: "
                + ama.withdraw(100.00, "4321"));

        try {
            new MoMoWallet("Invalid Number", "241234567", "1111");
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid phone number caught: "
                    + exception.getMessage());
        }

        System.out.println(ama);
        System.out.println(kwame);
    }
}
