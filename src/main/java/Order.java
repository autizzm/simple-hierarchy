public class Order {
    private String productName;
    private int amt;

    public Order(String productName, int amt){
        this.productName = productName;
        this.amt = amt;
    }

    public int getAmt() {
        return amt;
    }

    public String getProductName() {
        return productName;
    }
}
