public class Main {
    public static void main(String[] args) {
        Electronic e=new Electronic(50000);
        e.calculateDiscount();

    }
    
}
abstract class Product{
    int productid;
    String productname;
    double price;
    public Product(double price) {
        this.price=price;
    }

    abstract void calculateDiscount();
}
class Electronic extends Product{
    Electronic(double price){
        super(price);
    }
    @Override
    void calculateDiscount(){
        double discount=price*0.10;
        double finalp=price-discount;
        System.out.println("original price :"+price);
        System.out.println("discount amount :"+discount);
        System.out.println("final price :"+finalp);

    }


}
