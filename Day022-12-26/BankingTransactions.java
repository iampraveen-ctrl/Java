class BankingTransactions {

    static class Account {

        int accountNo;
        double balance;
        String log = "";

        Account(int accountNo, double balance) {
            this.accountNo = accountNo;
            this.balance = balance;
        }

        void transfer(double amount, Account to) {
            transfer(amount, to, "Normal Transfer");
        }

        void transfer(double amount, Account to, String remark) {
            transfer(amount, to, true, remark);
        }

        void transfer(double amount, Account to, boolean notifyBySms) {
            transfer(amount, to, notifyBySms, "Bank Transfer");
        }

        void transfer(Account to, double amount) {
            transfer(amount, to, "Reverse Parameter Transfer");
        }

        private void transfer(double amount, Account to,
                              boolean notifyBySms, String remark) {

            if (amount <= 0) {
                System.out.println("Invalid Amount");
                return;
            }

            if (balance < amount) {
                System.out.println("Insufficient Balance");
                return;
            }

            balance -= amount;
            to.balance += amount;

            String message = "Transferred Rs." + amount +
                    " from " + accountNo +
                    " to " + to.accountNo +
                    " | " + remark;

            log += message + "\n";
            to.log += message + "\n";

            System.out.println(message);

            if (notifyBySms) {
                System.out.println("SMS Notification Sent");
            }
        }

        void display() {
            System.out.println("Account: " + accountNo);
            System.out.println("Balance: " + balance);
            System.out.println("Transaction Log:\n" + log);
        }
    }

    public static void main(String[] args) {

        Account a1 = new Account(101, 10000);
        Account a2 = new Account(102, 5000);

        a1.transfer(1000, a2);
        a1.transfer(500, a2, "UPI Payment");
        a1.transfer(200, a2, true);
        a2.transfer(a1, 300);

        System.out.println("\nAccount 1 Details");
        a1.display();

        System.out.println("\nAccount 2 Details");
        a2.display();
    }
}