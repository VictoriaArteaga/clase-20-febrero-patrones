public class BankAccount implements cloneableAccount{

    //Atributos obligatorios:
    private String ownerName;
    private String accountNumber;
    private double balance;

    // Atributos opcionales:
    private boolean creditCard;
    private boolean overDraft;
    private double interestRate;
    private boolean insurance;

    // Constructor.
    public BankAccount() {
        // Constructor vacío en esta clase (Producto).
    }

    // Uso de la interfaz
    @Override
    public BankAccount clone() {
        try {
            BankAccount clone = (BankAccount) super.clone();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Error cloning BankAccount", e);
        }
    }

    // Setters

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setCreditCard(boolean creditCard) {
        this.creditCard = creditCard;
    }

    public void setOverDraft(boolean overDraft) {
        this.overDraft = overDraft;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public void setInsurance(boolean insurance) {
        this.insurance = insurance;
    }

    @Override
    public String toString() {
        return "Bank Account { " + ", \n" +
                "Owner Name: " + ownerName + ", \n" +
                "Account Number: " + accountNumber + ", \n" +
                "Balance: " + balance + ", \n" +

                "Credit Card: " + creditCard + ", \n" +
                "Over Draft: " + overDraft + ", \n" +
                "Interest Rate: " + interestRate + "\n" +
                "Insurance: " + insurance + "\n" +
                "}";
    }
}
