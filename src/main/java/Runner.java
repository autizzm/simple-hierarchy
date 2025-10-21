public class Runner {
    public static void main(String[] args) {
        Human founder = new Human();
        RetailCompany company = new RetailCompany(founder);
        Store store = new Store();
        store.addProduct("cookie", 5, 8.0);
        company.addStore(store);

        Order order1 = new Order("cookie", 2);
        Order order2 = new Order("coadfg", 2);
        try {
            store.processPurchase(order1);
            store.processPurchase(order2);

        } catch(ProductNotFoundException e){
            System.out.println("Caught product not found exception");
        }
    }
}
