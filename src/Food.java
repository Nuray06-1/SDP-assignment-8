public class Food implements Product{
    private String name;
    private double price;
    private boolean isPerishable;

    public Food(String name, double price, boolean isPerishable){
        this.name = name;
        this.price = price;
        this.isPerishable = isPerishable;
    }
    public String getName(){
        return name;
    } public double getPrice(){
        return price;
    } public boolean isPerishable(){
        return isPerishable;
    }
    @Override
    public void accept(Visitor visitor){
        visitor.visit(this);
    }
}
