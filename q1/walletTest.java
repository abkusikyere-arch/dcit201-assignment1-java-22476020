public class walletTest {
    public static void main(String[] args) {
        MomoWallet abena = new MomoWallet("abena M.", "0234567890", "1234");
        MomoWallet kwame = new MomoWallet("kwame A.", "0987654321", "5678");


        System.out.println("Valid deposit of 8000: " + abena.deposit(8000));
        System.out.println("Invalid deposit of -50: " + abena.deposit(-50));
        System.out.println("Withdraw 100 with wrong PIN: " + abena.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + abena.withdraw(500, "1234"));
        System.out.println("Transfer 1000 to kwame: " + abena.transfer(1000, kwame, "1234"));
        System.out.println("Withdraw 20000(more than balance): " + abena.withdraw(20000, "1234"));
        System.out.println("Withdraw 4000(breaks daily limit): " + abena.withdraw(4000, "1234"));
        System.out.println("Change PIN: " + abena.changePin("1234", "5678"));

        try{
            new MomoWallet("Yaa Owusu", "012345", "1111");
            System.out.println("Invalid phone number was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("invalid phone number was accepted: " + e.getMessage());
        }

        System.out.println(abena);
        System.out.println(kwame);
    }
}