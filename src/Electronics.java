public class Electronics implements Product{
    String name;
    double price;

    public Electronics(String name, double price){
        this.name = name;
        this.price = price;
    }
    public String getName(){
        return name;
    } public double getPrice(){
        return price;
    }
    @Override
    public void accept(Visitor visitor){
        visitor.visit(this);
    }
}
