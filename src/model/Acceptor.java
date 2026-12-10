package model;

import strategy.AcceptorStrategy;

public class Acceptor {
    
    private AcceptorStrategy strategy;

    public Acceptor(AcceptorStrategy strategy){
        this.strategy = strategy;
    }

    public void setStrategy(AcceptorStrategy strategy){
        this.strategy = strategy;
    }

    public void topUp(){
        strategy.topUp();
    }

    public boolean pay(int price){
        return strategy.pay(price);
    }

    public int getAmount(){
        return strategy.getAmount();
    }

    public void setAmount(int amount){
        strategy.setAmount(amount);
    }
}
