public class Main {
    public static void main(String[] args) {
        System.out.println("Демонстрація роботи\n");
        Money price = Money.ofDollars(100.00); //
        double percent = 10.0; //
        DiscountPolicy policy = new PercentDiscountPolicy(percent);
        Money discountedPrice = policy.apply(price); //
        System.out.println("Початкова ціна: " + price);
        System.out.println("Знижка: " + percent + "%");
        System.out.println("Ціна після знижки: " + discountedPrice);
        System.out.println("--------------------------------------");

        DiscountPolicy noDiscount = new NoDiscountPolicy();
        System.out.println("Без знижки: " + noDiscount.apply(price)); //
        System.out.println("--------------------------------------");

        double invalidPercent = 120.0; //
        System.out.println("Спроба встановити знижку " + invalidPercent + "%...");
        try {
            DiscountPolicy badPolicy = new PercentDiscountPolicy(invalidPercent);
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage()); //
        }
    }
}