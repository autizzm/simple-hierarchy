import java.util.ArrayList;
import java.util.List;

public class RetailCompany extends Company{
    private List<Exploitable> stores = new ArrayList<>();

    RetailCompany(Human f){
        super(f);
    }

    public void addStore(Store store){
        this.stores.add(store);
    }

    public void collectTribute(){
        //it's revenue is infinite -> no point to count it
        //we rip 'em off for fun
        for(Exploitable store : stores){
            store.ripOff();
        }
    }

    public void printStoreNames(){
        for(Exploitable exploitable : stores){
            Store store = (Store) exploitable;
            System.out.println(store.getName());
        }
    }
}
