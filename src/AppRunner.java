import enums.ActionLetter;
import model.*;
import strategy.AcceptorStrategy;
import strategy.CardAcceptor;
import strategy.CashAcceptor;
import strategy.CoinAcceptor;
import util.UniversalArray;
import util.UniversalArrayImpl;

import java.util.Scanner;

public class AppRunner {

    private final UniversalArray<Product> products = new UniversalArrayImpl<>();

    private Acceptor acceptor;
    private CoinAcceptor coinAcceptor = new CoinAcceptor(0);
    private CardAcceptor cardAcceptor = new CardAcceptor(0);
    private CashAcceptor cashAcceptor = new CashAcceptor(0);

    private static boolean isExit = false;

    private AppRunner() {

        products.addAll(new Product[]{
                new Water(ActionLetter.B, 20),
                new CocaCola(ActionLetter.C, 50),
                new Soda(ActionLetter.D, 30),
                new Snickers(ActionLetter.E, 80),
                new Mars(ActionLetter.F, 80),
                new Pistachios(ActionLetter.G, 130)
        });
    }

    public static void run() {
        AppRunner app = new AppRunner();
        app.acceptor = new Acceptor(app.chooseAcceptorStrategy());

        while (!isExit) {
            app.startSimulation();
        }
    }

    private void startSimulation() {
        print("В автомате доступны:");
        showProducts(products);

        print("Баланс: " + acceptor.getAmount());

        UniversalArray<Product> allowProducts = new UniversalArrayImpl<>();
        allowProducts.addAll(getAllowedProducts().toArray());
        chooseAction(allowProducts);

    }

    private UniversalArray<Product> getAllowedProducts() {
        UniversalArray<Product> allowProducts = new UniversalArrayImpl<>();
        for (int i = 0; i < products.size(); i++) {
            if (acceptor.getAmount() >= products.get(i).getPrice()) {
                allowProducts.add(products.get(i));
            }
        }
        return allowProducts;
    }

    private void chooseAction(UniversalArray<Product> products) {
        print(" a - Пополнить баланс");
        showActions(products);
        print(" s - Поменять способ оплаты");
        print(" h - Выйти");
        String action = fromConsole().substring(0, 1);
        if("s".equalsIgnoreCase(action)){
            acceptor.setStrategy(chooseAcceptorStrategy());
            return;
        }
        if ("a".equalsIgnoreCase(action)) {
            acceptor.topUp();
            return;
        }
        try {
            for (int i = 0; i < products.size(); i++) {
                if (products.get(i).getActionLetter().equals(ActionLetter.valueOf(action.toUpperCase()))) {
                    if(acceptor.pay(products.get(i).getPrice())){
                        System.out.println("Куплено: " + products.get(i).getName() + "\n");
                    }
                    break;
                }
            }
        } catch (IllegalArgumentException e) {
            if ("h".equalsIgnoreCase(action)) {
                isExit = true;
            } else {
                print("Недопустимая буква. Попрбуйте еще раз.");
                chooseAction(products);
            }
        }
    }

    private AcceptorStrategy chooseAcceptorStrategy() {

        print("\nВыберите способ оплаты:");
        print("1 - Монеты");
        print("2 - Банковская карта");
        print("3 - Купюры");

        String choice = fromConsole().trim();
        switch (choice) {
            case "1":
                System.out.println("\nВыбран способ оплаты монетами!\n");
                return coinAcceptor;
            case "2":
                System.out.println("\nВыбран способ оплаты банковской картой!\n");
                return cardAcceptor;
            case "3":
                System.out.println("\nВыбран способ оплаты купюрами!\n");
                return cashAcceptor;
            default:
                System.out.println("\nАвтоматически выбран способ оплаты монетами!\n");
                return coinAcceptor;
        }
    }

    private void showActions(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            print(String.format(" %s - %s", products.get(i).getActionLetter().getValue(), products.get(i).getName()));
        }
    }

    private String fromConsole() {
        return new Scanner(System.in).nextLine();
    }

    private void showProducts(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            print(products.get(i).toString());
        }
    }

    private void print(String msg) {
        System.out.println(msg);
    }
}
