
class Billing {

    static long toPaise(String rupees) {
        int dot = rupees.indexOf('.');
        
        long rs = Long.parseLong(rupees.substring(0, dot));
        String p = rupees.substring(dot + 1);

        if (p.length() == 1)
            p = p + "0";

        return rs * 100 + Long.parseLong(p);
    }

    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    static String format(long paise) {
        long rupees = paise / 100;
        long remaining = paise % 100;

        if (remaining < 10)
            return "Rs. " + rupees + ".0" + remaining;

        return "Rs. " + rupees + "." + remaining;
    }

    public static void main(String[] args) {

        long a = toPaise("0.10");
        long b = toPaise("0.20");

        System.out.println("0.1 + 0.2 = " + format(a + b));

        long item1 = toPaise("100.00");
        long item2 = toPaise("50.50");
        long item3 = toPaise("25.25");

        long total = item1 + item2 + item3;

        System.out.println("Original Bill: " + format(total));

        long discount = applyDiscount(total, 12);
        System.out.println("After Discount: " + format(discount));

        long finalBill = addGst(discount, 18);
        System.out.println("Final Bill: " + format(finalBill));
    }
}

