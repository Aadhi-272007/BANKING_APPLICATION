# Banking Application

## Objective
A menu-driven Java console application that simulates basic bank account
operations, with strong input validation and exception handling.
Built for Java Development Internship, Week 1, Task 2.

## Features
- **Deposit:** accepts only a valid positive amount and shows the updated balance
- **Withdraw:** accepts only a positive amount, checks the balance first and rejects overdrafts with a clear message
- **Balance Inquiry:** shows the current balance, e.g. `Current Balance: 12500.00`
- **Transaction History (optional feature):** lists the opening balance, deposits and withdrawals with the balance after each one
- **Exit**
- Exception handling for non-numeric input, negative or zero amounts, `NaN`/`Infinity`, overdrafts and invalid menu choices (no crashes)

## Technologies Used
- Java 17+ (uses switch expressions; tested on Java 21)
- No external libraries

## File Structure
```
banking_application/
├── src/
│   ├── Main.java                       # Starts the application
│   ├── BankingApp.java                 # Menu logic and user interaction
│   ├── BankAccount.java                # Private balance, deposit(), withdraw(), getBalance()
│   └── InsufficientFundsException.java # Custom exception for overdraft attempts
├── screenshots/                        # Add your terminal screenshots here
└── README.md
```

## How to Compile and Run
1. Open a terminal inside the `banking_application` folder.
2. Compile:
   ```
   javac -d out src/*.java
   ```
   (On Windows Command Prompt use `src\*.java`.)
3. Run:
   ```
   java -cp out Main
   ```

## Sample Input and Output
```
===== Banking Application =====
Enter account holder name: Riya
Enter opening balance: 10000
Account created for Riya.

===== Main Menu =====
1. Deposit
2. Withdraw
3. Balance Inquiry
4. Transaction History
5. Exit
Enter your choice: 1
Enter deposit amount: 5000
Deposit successful.
Current Balance: 15000.00
Enter your choice: 1
Enter deposit amount: -50
Deposit failed. Amount must be greater than zero.
Enter your choice: 1
Enter deposit amount: abc
Invalid input. Please enter a numeric value.
Enter your choice: 2
Enter withdrawal amount: 20000
Withdrawal failed. Insufficient funds. Requested: 20000.00, available: 15000.00.
Enter your choice: 2
Enter withdrawal amount: 2500
Withdrawal successful.
Current Balance: 12500.00
Enter your choice: 4
===== Transaction History =====
1. Opening balance    10000.00 | Balance: 10000.00
2. Deposit             5000.00 | Balance: 15000.00
3. Withdrawal          2500.00 | Balance: 12500.00
Enter your choice: 9
Invalid choice. Please enter a number from 1 to 5.
Enter your choice: 5
Thank you for banking with us. Goodbye!
```

## Author
- Name: AADHI
- Program: AI/ML, Rajalakshmi Engineering College
- GitHub: https://github.com/Aadhi-272007/BANKING_APPLICATION
