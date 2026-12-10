package strategy;

import java.util.Scanner;

public class CoinAcceptor implements AcceptorStrategy{
    private int amount;

    public CoinAcceptor(int amount) {
        this.amount = amount;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public void topUp() {

        amount += 10;
        System.out.println("Успешное пополнение баланса на +10 монет!");
    }

    @Override
    public boolean pay(int price) {
        if (amount >= price) {
            amount -= price;
            System.out.println("Покупка прошла успешно! Остаток: "+ amount);
            return true;
        }

        System.out.println("Недостаточно средств! Баланс: " + amount);
        return false;
    }
}
