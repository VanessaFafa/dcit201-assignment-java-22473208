// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 1 - Encapsulation

public class MoMoWallet {

    // Private fields
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // Daily withdrawal limit
    public static final double DAILY_LIMIT = 5000.0;

    // Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("[0-9]{10}") || !phoneNumber.startsWith("0")) {
            throw new IllegalArgumentException("Invalid phone number.");
        }

        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("Invalid PIN.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // Deposit money
    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }

    // Withdraw money
    public boolean withdraw(double amount, String pin) {

        if (pin == null || !this.pin.equals(pin)) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

    // Transfer money
    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null || to == this) {
            return false;
        }

        if (withdraw(amount, pin)) {
            to.deposit(amount);
            return true;
        }

        return false;
    }

    // Change PIN
    public boolean changePin(String oldPin, String newPin) {

        if (oldPin == null || !this.pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("[0-9]{4}")) {
            return false;
        }

        this.pin = newPin;

        return true;
    }

    // Getters
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7, 10);
    }

    // Display wallet information
    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS "
                + String.format(java.util.Locale.US, "%.2f", balance);
    }
}
