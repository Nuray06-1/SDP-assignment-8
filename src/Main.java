public class Main {
    public static void main(String[] args) {
        Product apple = new Food("Apple", 2.0, true);
        Product chicken = new Food("Chicken", 10.0, true);
        Product candy = new Food("Candy", 2.0, false);
        Product laptop = new Electronics("Laptop", 1000.0);
        Product phone = new Electronics("Iphone", 578.0);
        
        System.out.println("=== Price Calculation ===");
        PriceCalculator price = new PriceCalculator();
        apple.accept(price);
        chicken.accept(price);
        candy.accept(price);
        laptop.accept(price);
        phone.accept(price);
        System.out.println("Total price: " + price.getTotal());
        
        System.out.println("\n=== Tax Calculation ===");
        TaxCalculator tax = new TaxCalculator();
        apple.accept(tax);
        chicken.accept(tax);
        candy.accept(tax);
        laptop.accept(tax);
        phone.accept(tax);
        System.out.println("Total tax: " + tax.getTotalTax());
    }
}