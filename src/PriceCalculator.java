public class PriceCalculator implements Visitor{
    private double total = 0;

    public void visit(Food food){
        double price = food.getPrice();
        if(food.isPerishable()){
            price = price * 1.3;
        }
        System.out.println(food.getName() + ", price: " + price);
        total = total + price;
    }
    public void visit(Electronics electronics){
        double price = electronics.getPrice() * 1.2;
        System.out.println(electronics.getName() + ", price: " + price);
        total = total + price;
    }
    public double getTotal(){
        return total;
    }
}
