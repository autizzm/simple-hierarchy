public abstract class Company {

    private String name;
    private Human founder;

    Company(Human founder){
        this.founder = founder;
    };

    public Human getFounder() {
        return founder;
    }

    public String getName() {
        return name;
    }
}
