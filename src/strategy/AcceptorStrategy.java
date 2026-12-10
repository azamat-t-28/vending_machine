package strategy;

public interface AcceptorStrategy {

    public void topUp();

    public boolean pay(int price);
    
    public int getAmount();

    public void setAmount(int sum);
}
