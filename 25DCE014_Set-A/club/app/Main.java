package club.app;
import club.model.*;

public class Main {
    public static void main(String[]yakshStrings){
        Membership[] arr=new Membership[4];
        arr[0]=new BasicMembership("Asha",3);
    arr[1]=new BasicMembership("Ravi");
            arr[2]=new PremiumMembership("Meera",6);
          arr[3]=new PremiumMembership("Karan",12);

        for (Membership m:arr){
            System.out.println("Created: "+m.receipt());
        }
        try{
            BasicMembership b=new BasicMembership("Tina",0);
        }
        catch (InvalidDurationException e){
            System.out.println("Rejected: "+e.getMessage());
        }
        
        int[] days={20,15,30,10};
        String[] names={"Meera","Meera","Karan","Asha"};

        for (int i=0;i<arr.length;i++) {

            Membership m=arr[i];

            if (m instanceof Freezable) {
                Freezable f=(Freezable)m;
         try{
             f.freeze(days[i]);
                    System.out.println(names[i]+": frozen "+days[i]+" day(s)");
         }
          catch(FreezeLimitException e){
                    System.out.println(names[i]+": "+e.getMessage());
                }

            }else{
                System.out.println(names[i]+": freezing not available for "+m.type());
            }
        }

        double total=0;

        for (Membership m:arr) {
            total=total+m.totalFee();
        }
        System.out.println("Memberships created: "+Membership.getCreated());
        System.out.printf("Total fees: Rs. %.2f%n",total);
    }
}
