package strategy;

import java.util.Scanner;

public class CardAcceptor implements AcceptorStrategy {
    private int amount;

    public CardAcceptor(int amount) {
        this.amount = amount;
    }

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public void topUp() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите номер карты: ");
        String cardNumber = scanner.nextLine();

        System.out.print("Введите одноразовый пароль: ");
        String otp = scanner.nextLine();

        if (cardNumber.isBlank() || otp.isBlank()) {
            System.out.println("Ошибка ввода. Оплата картой отменена.");
            return;
        }

        System.out.print("Введите сумму пополнения: ");
        if (scanner.hasNextInt()) {
            int deposit = scanner.nextInt();
            scanner.nextLine();
            if (deposit > 0) {
                this.amount += deposit;
                System.out.println("Оплата подтверждена. Баланс пополнен на " + deposit);
            } else {
                System.out.println("Сумма должна быть больше нуля.");
            }
        } else {
            System.out.println("Введите корректное число.");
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

        System.out.println("Недостаточно средств! Баланс: " + amount);
        return false;
    }
}