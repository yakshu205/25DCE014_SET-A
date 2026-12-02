package club.model;

public class PremiumMembership extends BasicMembership implements Freezable{
    private int froz=0;
    public PremiumMembership(String name , int month){
        super(name,month);
    }
    public PremiumMembership(String name){
        super(name);
    }
    public String type(){
        return "PREMIUM";
    }
    public double monthlyFee(){
        return 2500;
    }
    public double totalFee(){
        double amt=super.totalFee();
        if(month>=6){
            amt=amt-(amt*0.10);

        }
        return amt;
    }
    public void freeze(int days) throws FreezeLimitException{
       if(froz+days > MAX_FREEZE_DAYS){
                throw new FreezeLimitException("Freeze limit exceeded :only"+(MAX_FREEZE_DAYS - froz)+"days(s) left ");
       } 

       froz=froz+days;
    }
    public int getFrozenDays(){
        return froz;
    }
}
