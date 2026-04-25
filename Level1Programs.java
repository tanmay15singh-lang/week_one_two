public class Level1Programs {

    public static void main(String[] args) {

        // 1. Harry's Age
        int birthYear = 2000;
        int currentYear = 2024;
        int age = currentYear - birthYear;

        System.out.println("Harry's age in 2024 is " + age);

        // 2. Sam's Average PCM
        int maths = 94;
        int physics = 95;
        int chemistry = 96;

        double average = (maths + physics + chemistry) / 3.0;

        System.out.println("Sam’s average mark in PCM is " + average);

        // 3. Km to Miles
        double km = 10.8;
        double miles = km * 1.6;

        System.out.println("The distance " + km + " km in miles is " + miles);

        // 4. Profit & Percentage
        double costPrice = 129;
        double sellingPrice = 191;

        double profit = sellingPrice - costPrice;
        double profitPercent = (profit / costPrice) * 100;

        System.out.println(
                "The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice + "\n" +
                "The Profit is INR " + profit + " and the Profit Percentage is " + profitPercent + "%"
        );
    }
}