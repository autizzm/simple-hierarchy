import java.util.*;

public class Store implements Exploitable {

    protected double revenue;
    protected List<Product> products = new ArrayList<>();
    protected String name;

     private class Product implements Comparable<Product>{
         private double price;
         private String name;
         private int amtLeft;

        Product(String name, double price, int amtInStock){
            this.amtLeft = amtInStock;
            this.price = price;
            this.name = name;
        }

         Product(String name){
             this.name = name;
         }

         @Override
         public int compareTo(Product o) {
             return name.hashCode() - o.name.hashCode();
         }
     }

     public void addProduct(String name, int amt, double price){
         this.products.add(new Product(name, price, amt));
     }

    public String getName() {
        return name;
    }

    public double getRevenue() {
        return revenue;
    }

    public boolean processPurchase(Order order){
        double someRandomPercentThatShouldBesStoredSomewhereElseButImLazy = 0.08;
         int index = Collections.binarySearch(this.products, new Product(order.getProductName()));
         if(index < 0)
             throw new ProductNotFoundException(""); //product not found
        Product purchasedProduct = this.products.get(index);
        if(purchasedProduct.amtLeft < order.getAmt())
            return false;
        this.revenue += purchasedProduct.price * (1 + someRandomPercentThatShouldBesStoredSomewhereElseButImLazy);
        purchasedProduct.amtLeft -= order.getAmt();
        return true;
    }

    public double ripOff(){
        double someRandomPercentThatShouldBesStoredSomewhereElseButImLazy_2 = 0.3;
        double sumToBePaid = this.revenue * someRandomPercentThatShouldBesStoredSomewhereElseButImLazy_2;
        this.revenue -= sumToBePaid;
        return sumToBePaid;
    }
}
