package club.model;

public class BasicMembership extends Membership {

    public BasicMembership(String name , int month){
        super(name,month);
    }
    public BasicMembership(String name){
        super(name);
    }
    public String type(){
        return "BASIC";
    }
    public double monthlyFee(){
        return 1000;
    }
}
