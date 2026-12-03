
class FundTransfer {

    // 1. NEFT Transfer
    void transfer(long accountNumber, double amount) {
        System.out.println("NEFT Transfer Successful");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Transferred Amount: Rs." + amount);
        System.out.println("Transaction Fee: Rs.0");
    }

    // 2. UPI Transfer
    void transfer(String upiId, double amount) {
        if (amount > 100000) {
            System.out.println("UPI Transfer Rejected");
            System.out.println("Maximum limit is Rs.1,00,000");
        } else {
            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Transferred Amount: Rs." + amount);
        }
    }

    // 3. IMPS Transfer or NEFT Transfer
    void transfer(long accountNumber, double amount,
                  boolean isImmediate) {

        if (isImmediate) {
            double fee = 5;
            double gst = fee * 18 / 100;
            double totalDeduction = fee + gst;

            System.out.println("IMPS Transfer Successful");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Transferred Amount: Rs." + amount);
            System.out.println("Transaction Fee: Rs." + fee);
            System.out.println("GST: Rs." + gst);
            System.out.println("Total Deduction: Rs." + totalDeduction);
            System.out.println("Total Amount: Rs." +
                               (amount + totalDeduction));

        } else {
            transfer(accountNumber, amount);
        }
    }

    // 4. Mobile Wallet Transfer
    void transfer(String mobile, int amount) {
        System.out.println("Mobile Wallet Transfer Successful");
        System.out.println("Mobile Number: " + mobile);
        System.out.println("Transferred Amount: Rs." + amount);
    }

    public static void main(String[] args) {

        FundTransfer ft = new FundTransfer();

        ft.transfer(123456789L, 5000.0);

        System.out.println();

        ft.transfer("praveen@upi", 2000.0);

        System.out.println();

        ft.transfer(987654321L, 3000.0, true);

        System.out.println();

        ft.transfer(987654321L, 4000.0, false);

        System.out.println();

        ft.transfer("9876543210", 1500);
    }
}
