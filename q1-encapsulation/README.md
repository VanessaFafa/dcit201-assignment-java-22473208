Question 1: Encapsulation

This question demonstrates the OOP principle of encapsulation using a Mobile Money Wallet system.

Implementation

The MoMoWallet class uses private fields to protect sensitive information such as the owner’s name, phone number, PIN and wallet balance.

The class provides methods to:
	•	Deposit money.
	•	Withdraw money using a PIN.
	•	Transfer money between wallets.
	•	Change a PIN.
	•	Check wallet balance and transaction count.
	•	Display a masked phone number.

Validation

The program checks for invalid phone numbers, incorrect PINs, insufficient balances, invalid deposit amounts and daily withdrawal limits.

Testing

The WalletTest class creates wallet objects and tests successful and unsuccessful transactions.

This demonstrates how encapsulation protects data and controls access through public methods.