package club.model;

public class FreezeLimitException extends Exception{
    public FreezeLimitException(String ms){
        super(ms);
    }
}
