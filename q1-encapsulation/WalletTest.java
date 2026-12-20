// Name: SARPONG DENTEH | Student ID: 22471728 | Question: 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asante", "0559876543", "4321");

        System.out.println("Valid deposit: " + ama.deposit(1000.0));
        System.out.println("Invalid deposit: " + ama.deposit(0.0));
        System.out.println("Wrong-PIN withdrawal: " + ama.withdraw(100.0, "9999"));
        System.out.println("Successful withdrawal: " + ama.withdraw(200.0, "1234"));
        System.out.println("Transfer: " + ama.transfer(kojo, 300.0, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 10.0, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10.0, "1234"));
        System.out.println("Withdrawal above balance: " + ama.withdraw(600.0, "1234"));

        ama.deposit(6000.0);
        System.out.println("Withdrawal above daily limit: " + ama.withdraw(4501.0, "1234"));
        System.out.println("PIN change with wrong old PIN: " + ama.changePin("9999", "5678"));
        System.out.println("PIN change with invalid new PIN: " + ama.changePin("1234", "56x8"));
        System.out.println("PIN change: " + ama.changePin("1234", "5678"));
        System.out.println("Invalid phone caught: " + catchesInvalidPhone());
        System.out.println("Invalid PIN caught: " + catchesInvalidPin());

        System.out.println(ama);
        System.out.println(kojo);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kojo transactions: " + kojo.getTransactionCount());
    }

    private static boolean catchesInvalidPhone() {
        try {
            new MoMoWallet("Invalid", "2412345678", "1234");
            return false;
        } catch (IllegalArgumentException exception) {
            return true;
        }
    }

    private static boolean catchesInvalidPin() {
        try {
            new MoMoWallet("Invalid", "0241234567", "12");
            return false;
        } catch (IllegalArgumentException exception) {
            return true;
        }
    }
}
