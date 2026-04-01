package Classes.Menu;

import Classes.Input;

public class Main {
    public static void main(String[] args) {
        init();
        return;
    }

    public static void init() {
        MenuHelper menuHelper = new MenuHelper(30);
        Input input = new Input();

        MenuActions menuActions = new MenuActions(menuHelper, input);

        mainMenu(menuHelper, input, menuActions);
        input.onClose();
        return;
    }

    public static void mainMenu(MenuHelper menuHelper, Input input, MenuActions menuActions) {
        while (true) {
            System.out.println(menuHelper.stringSeparator("МЕНЮ"));

            System.out.println("Выберите действие: ");
            System.out.println("1. Создать напиток");
            System.out.println("2. Изменить напиток");
            System.out.println("3. Удалить напиток");
            System.out.println("4. Вывести все напитки");
            System.out.println("5. Выход");

            while (true) {
                System.out.println(menuHelper.stringSeparator());
                System.out.print("Введите число: ");
                int choice = input.inputInt();

                switch (choice) {
                    case 1:
                        menuActions.createBeverageMenu();
                        break;
                    case 2:
                        menuActions.changeBeverageMenu();
                        break;
                    case 3:
                        menuActions.deleteBeverageMenu();
                        break;
                    case 4:
                        menuActions.printBeveragesMenu();
                        break;
                    case 5:
                        System.out.println("Приходите снова!");
                        return;
                    default:
                        System.out.println(menuHelper.errorChoice());
                        continue;
                }

                break;
            }
        }
    }
}
