// Builder concreto.
public class BankAccountBuilder implements AccountBuilder{

    private BankAccount bankAccount;

    public BankAccountBuilder(){
        resetAccount();
    }

    @Override
    public void resetAccount() {
        this.bankAccount = new BankAccount();
    }

    @Override
    public void buildBasicInformation(String ownerName,
                                      String accountNumber,
                                      double balance) {

        bankAccount.setOwnerName(ownerName);
        bankAccount.setAccountNumber(accountNumber);
        bankAccount.setBalance(balance);

    }

    @Override
    public void addCard(boolean enabled) {
        bankAccount.setCreditCard(enabled);
    }

    @Override
    public void addOverdraft(boolean enabled) {
        bankAccount.setOverDraft(enabled);
    }

    @Override
    public void addInterestRates(double amount) {
        if (amount < 0 ) {
            throw new IllegalStateException("Interest rate cannot be negative");
        }
        bankAccount.setInterestRate(amount);
    }

    @Override
    public void addInsurance(boolean enabled) {
        bankAccount.setInsurance(enabled);
    }

    public BankAccount getResult() {
        return bankAccount;
    }
}
