public interface AccountBuilder {

    void resetAccount();
    void buildBasicInformation(String ownerName,
                               String accountNumber,
                               double balance);
    void addCard(boolean enabled);
    void addOverdraft(boolean enabled);
    void addInterestRates(double amount);
    void addInsurance(boolean enabled);
}
