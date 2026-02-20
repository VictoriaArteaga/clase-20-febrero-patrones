public class Main {
    public static void main(String[] args) {

        BankAccountBuilder bankAccountBuilder = new BankAccountBuilder();
        AccountDirector director = new AccountDirector(bankAccountBuilder);

        director.createSavingsAccount(
                "PROTOTYPE", "000", 0
        );
        AccountPrototypeRegistry.addPrototype(
                "SAVINGS",
                bankAccountBuilder.getResult()
        );

        director.createPremiumAccount("PROTOTYPE", "000", 0);
        AccountPrototypeRegistry.addPrototype(
                "PREMIUM",
                bankAccountBuilder.getResult()
        );

        // Clone Accounts.

        BankAccount account1 =
                AccountPrototypeRegistry.getPrototype("SAVINGS");
        account1.setOwnerName("Mavi Rosero");
        account1.setAccountNumber("SAV-001");
        account1.setBalance(1200000);

        BankAccount account2 =
                AccountPrototypeRegistry.getPrototype("PREMIUM");
        account2.setOwnerName("Daniel Gomez");
        account2.setAccountNumber("PRE-777");
        account2.setBalance(8000000);

        System.out.println(account1);
        System.out.println(account2);
    }
}