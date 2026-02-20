public class AccountDirector {

    private AccountBuilder builder;

    public AccountDirector(AccountBuilder builder) {
        this.builder = builder;
    }

    // Cuenta de Ahorros
    public void createSavingsAccount(
            String ownerName,
            String accountNumber,
            double balance) {

        builder.resetAccount();
        builder.buildBasicInformation(ownerName, accountNumber, balance);
        builder.addCard(true);
        builder.addOverdraft(false);
        builder.addInterestRates(0.2);
        builder.addInsurance(false);
    }

    // Cuenta Corriente
    public void createCheckingAccount(
            String ownerName,
            String accountNumber,
            double balance) {

        builder.resetAccount();
        builder.buildBasicInformation(ownerName, accountNumber, balance);
        builder.addCard(true);
        builder.addOverdraft(true);
        builder.addInterestRates(0.0);
        builder.addInsurance(true);
    }

    // Cuenta Premium
    public void createPremiumAccount(
            String ownerName,
            String accountNumber,
            double balance) {

        builder.resetAccount();
        builder.buildBasicInformation(ownerName, accountNumber, balance);
        builder.addCard(true);
        builder.addOverdraft(true);
        builder.addInterestRates(0.15);
        builder.addInsurance(true);
    }
}