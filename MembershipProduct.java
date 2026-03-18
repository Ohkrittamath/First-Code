//Name: กฤตเมธ เศรษฐากา
//ID: 6887006 
//Section: 1
public class MembershipProduct extends Product {
    private boolean requiresMember;

    public MembershipProduct(String name, double price, boolean requiresMember) { 
        super(name, price);
        this.requiresMember = requiresMember;
        System.out.println("Membership product is created ...");
    }

    // public boolean isRequiresMember() {
    //     return requiresMember;
    // }


    public boolean canPurchase(boolean isCustomerMember) {
        if (requiresMember) {
            return isCustomerMember; 
        }
        return true; 
    }

    @Override
    public String toString() {
        return super.toString() + ", Member Required: " + requiresMember;
    }
}