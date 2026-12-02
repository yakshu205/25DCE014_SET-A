package club.model;
public abstract class Membership {
             private final String id;
             private final String name;
             protected int month;
             private static int co;

             public Membership(String name , int month){
                if(month<1 || month>24){
                    throw new InvalidDurationException("Invalid duration: "+month);

                }
                this.name=name;
                this.month=month;
                co++;
                this.id=String.format("FC%03d",co);


                
             }
             public Membership(String name){
                this(name,1);
             }
            public String getId(){
                return id;
            }
            public String getName(){
                return name;
            }
            public int getMonth(){
                return month;
            }
            public abstract String type();
            public abstract double monthlyFee();
            public double totalFee(){
                 return monthlyFee()*month;
            }
            public String receipt(){
                return id+" "+name+" "+type()+" "+month+"month(s) Rs." +String.format("%.2f",totalFee());
            }
            public static int getCreated(){
                return co;
            }


            
}