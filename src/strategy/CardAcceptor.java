package strategy;

import java.util.Scanner;

public class CardAcceptor implements AcceptorStrategy {

    private int amount;
    private String cardOpt = "1234";
    private String cardNumber = "123456789";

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
            System.out.println("Ошибка ввода. Оплата картой отменена.\n");
            return;
        }

        if(!cardOpt.equals(otp) || !this.cardNumber.equals(cardNumber)){
            System.out.println("Неверный номер карты или одноразовый пароль! Оплата картой отменена.\n");
            return;
        }

        System.out.print("Введите сумму пополнения: ");
        if (scanner.hasNextInt()) {
            int deposit = scanner.nextInt();
            scanner.nextLine();
            if (deposit > 0) {
                this.amount += deposit;
                System.out.println("Оплата подтверждена. Баланс пополнен на " + deposit + "\n");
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