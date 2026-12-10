package strategy;

import java.util.Scanner;

public class CashAcceptor implements AcceptorStrategy{
    private int amount;

    public CashAcceptor(int amount) {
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

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите сумму пополнения: ");
        if (scanner.hasNextInt()) {
            int cash = scanner.nextInt();
            scanner.nextLine();
            if (cash > 0) {
                this.amount += cash;
                System.out.println("Оплата подтверждена. Баланс пополнен на " + cash + "\n");
            } else {
                System.out.println("Сумма должна быть больше нуля.\n");
            }
        } else {
            System.out.println("Введите корректное число.\n");
            scanner.nextLine();
        }
    }

    @Override
    public boolean pay(int price) {
        if (amount >= price) {
            amount -= price;
            System.out.println("Покупка прошла успешно! Остаток: "+ amount);
            return true;
        }

        System.out.println("Недостаточно средств! Баланс: " + amount + "\n");
        return false;
    }
}
