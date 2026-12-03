class Billing {

    static long toPaise(String rupees) {

        String[] parts = rupees.split("\\.");

        long whole = Long.parseLong(parts[0]);
        long paise = 0;

        if (parts.length > 1) {
            String decimal = parts[1];

            if (decimal.length() == 1)
                decimal += "0";

            else if (decimal.length() > 2)
                decimal = decimal.substring(0, 2);

            paise = Long.parseLong(decimal);
        }

        return whole * 100 + paise;
    }

    static long applyDiscount(long paise, int percent) {

        return (paise * (100 - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {

        return (paise * (100 + rate) + 50) / 100;
    }

    static String format(long paise) {

        long rupees = paise / 100;
        long remainingPaise = paise % 100;

        return "Rs. " + rupees + "." +
               (remainingPaise < 10 ? "0" : "") +
               remainingPaise;
    }

    public static void main(String[] args) {

        // Exact addition: 0.1 + 0.2
        long a = toPaise("0.10");
        long b = toPaise("0.20");

        long sum = a + b;

        System.out.println("0.1 + 0.2 = " + format(sum));

        // Three items
        long item1 = toPaise("100.00");
        long item2 = toPaise("200.00");
        long item3 = toPaise("300.00");

        long total = item1 + item2 + item3;

        System.out.println("Original Bill: " + format(total));

        long discounted = applyDiscount(total, 12);

        System.out.println("After 12% Discount: " +
                           format(discounted));

        long finalAmount = addGst(discounted, 18);

        System.out.println("After 18% GST: " +
                           format(finalAmount));
    }
}