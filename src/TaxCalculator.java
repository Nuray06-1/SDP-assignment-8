public class TaxCalculator implements Visitor{
    private double totalTax = 0;

    public void visit(Food food){
        double tax = food.getPrice() * 0.1;
        if(!food.isPerishable()){
            tax = tax * 0.5;
        }
        System.out.println("Food tax: " + tax);
        totalTax = totalTax + tax;
    }
    public void visit(Electronics electronics){
        double tax = electronics.getPrice() * 0.1;
        System.out.println("Electronics tax: " + tax);
        totalTax = totalTax + tax;
    }
    public double getTotalTax(){
        return totalTax;
    }
}
