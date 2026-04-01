package Classes.Menu;

import java.util.ArrayList;
import java.util.List;

import Classes.Beverage;
import Classes.DataBase;
import Classes.Input;
import Classes.Abstract.Ingredient;
import Classes.Ingredients.*;
import Interfaces.IElement;
import Classes.Actions.*;

public class MenuActions {
    private MenuHelper menuHelper;
    private Input input;
    private DataBase dataBase;

    public MenuActions(MenuHelper menuHelper, Input input) {
        this.menuHelper = menuHelper;
        this.input = input;

        dataBase = new DataBase();
    }

    public void createBeverageMenu() {
        System.out.println(menuHelper.stringSeparator("СОЗДАНИЕ НАПИТКА"));
        System.out.print("Введите название напитка: ");

        String beverageName = input.inputString();
        Beverage beverage = new Beverage(beverageName);
        addElementToBeverage(beverage);

        dataBase.addBeverage(beverage);
    }

    public void changeBeverageMenu() {
        System.out.println(menuHelper.stringSeparator("ИЗМЕНЕНИЕ НАПИТКА"));
        if (dataBase.getBeverages().isEmpty()) {
            System.out.println("Вы не создали ни одного напитка!");
            return;
        }

        printBeveragesList(true, true);

        Beverage beverage;
        while (true) {
            System.out.print("Введите номер напитка: ");
            int choice = input.inputInt();

            if (choice == (dataBase.getBeverages().size() + 1)) {
                return;
            }

            if (choice > dataBase.getBeverages().size()) {
                System.out.println(menuHelper.errorChoice());
                continue;
            }

            beverage = dataBase.getBeverages().get(choice - 1);
            break;
        }

        System.out.println(menuHelper.stringSeparator());
        System.out.println("1. Изменить напиток");
        System.out.println("2. Удалить элемент в напитке");
        System.out.println("3. Добавить элемент в напиток");

        while (true) {
            System.out.println(menuHelper.stringSeparator());
            System.out.print("Выберите действие: ");

            int choice = input.inputInt();

            switch (choice) {
                case 1:
                    changeBeverageElement(beverage);
                    break;
                case 2:
                    deleteBeverageElement(beverage);
                    break;
                case 3:
                    addElementToBeverage(beverage);
                    break;
                default:
                    System.out.println(menuHelper.errorChoice());
                    continue;
            }
            break;
        }
    }

    public void deleteBeverageMenu() {
        System.out.println(menuHelper.stringSeparator("УДАЛИТЬ НАПИТОК"));
        if (dataBase.getBeverages().isEmpty()) {
            System.out.println("Нечего удалять!");
            return;
        }

        printBeveragesList(true, true);

        int choice;
        while (true) {
            System.out.println(menuHelper.stringSeparator());
            System.out.print("Выберите напиток для удаления: ");
            
            choice = input.inputInt();

            if (choice > dataBase.getBeverages().size()) {
                System.out.println(menuHelper.errorChoice());
                continue;
            }
            break;
        }
        
        Beverage beverageToDel = dataBase.getBeverages().get(choice - 1);
        dataBase.delBeverage(beverageToDel);
    }

    public void printBeveragesMenu() {
        System.out.println(menuHelper.stringSeparator("ВСЕ НАПИТКИ"));
        printBeveragesList(false, false);

        return;
    }

    private void changeBeverageElement(Beverage beverage) {
        System.out.println(menuHelper.stringSeparator());
        if (beverage.getElements().isEmpty()) {
            System.out.println("В этом напитке нечего изменять!");
            return;
        }

        System.out.println(beverage.toString());
        
        IElement element;
        while (true) {
            System.out.print("Введите номер ингредиента к изменению: ");
            int choice = input.inputInt();

            if (choice > beverage.getElements().size()) {
                System.out.println(menuHelper.errorChoice());
                continue;
            }

            element = beverage.getElements().get(choice - 1);
            break;
        }

        System.out.println(menuHelper.stringSeparator());
        System.out.println("1. Добавить");
        System.out.println("2. Вскипятить");
        System.out.println("3. Перемолоть");
        System.out.println("4. Перемешать");
        System.out.println("5. Пролить");
        System.out.println("6. Взбить");

        while (true) {
            System.out.println(menuHelper.stringSeparator());
            System.out.print("Выберите действие: ");

            int choice = input.inputInt();
            List<Ingredient> ingredients = new ArrayList<>();
            switch (choice) {
                case 1:
                    ingredients = customersIngredientsChoice();
                    Add add = new Add(ingredients);
                    if (!add.getIngredients().isEmpty())
                        beverage.changeElement(element, add);
                    break;
                case 2:
                    ingredients = customersIngredientsChoice();
                    Boil boil = new Boil(ingredients);
                    if (!boil.getIngredients().isEmpty())
                        beverage.changeElement(element, boil);
                    break;
                case 3:
                    ingredients = customersIngredientsChoice();
                    Grind grind = new Grind(ingredients);
                    if (!grind.getIngredients().isEmpty())
                        beverage.changeElement(element, grind);
                    break;
                case 4:
                    ingredients = customersIngredientsChoice();
                    Mix mix = new Mix(ingredients);
                    if (!mix.getIngredients().isEmpty())
                        beverage.changeElement(element, mix);
                    break;
                case 5:
                    ingredients = customersIngredientsChoice();
                    Pour pour = new Pour(ingredients);
                    if (!pour.getIngredients().isEmpty())
                        beverage.changeElement(element, pour);
                    break;
                case 6:
                    ingredients = customersIngredientsChoice();
                    Shake shake = new Shake(ingredients);
                    if (!shake.getIngredients().isEmpty())
                        beverage.changeElement(element, shake);
                    break;
                default:
                    System.out.println(menuHelper.errorChoice());
                    continue;
            }
            break;
        }
    }

    private void deleteBeverageElement(Beverage beverage) {
        System.out.println(menuHelper.stringSeparator());
        if (beverage.getElements().size() == 1) {
            System.out.println("В этом напитке нечего удалять!");
            return;
        }

        System.out.println(beverage.toString());

        IElement element;
        while (true) {
            System.out.print("Введите номер действия для удаления: ");
            int choice = input.inputInt();

            if (choice > beverage.getElements().size()) {
                System.out.println(menuHelper.errorChoice());
                continue;
            }

            element = beverage.getElements().get(choice - 1);
            break;
        }

        beverage.delElement(element);
        return;
    }

    private void addElementToBeverage(Beverage beverage) {
        System.out.println(menuHelper.stringSeparator());
        System.out.println("1. Добавить");
        System.out.println("2. Вскипятить");
        System.out.println("3. Перемолоть");
        System.out.println("4. Перемешать");
        System.out.println("5. Пролить");
        System.out.println("6. Взбить");

        while (true) {
            System.out.println(menuHelper.stringSeparator());
            System.out.print("Выберите действие: ");

            int choice = input.inputInt();
            List<Ingredient> ingredients = new ArrayList<>();
            switch (choice) {
                case 1:
                    ingredients = customersIngredientsChoice();
                    Add add = new Add(ingredients);
                    if (!add.getIngredients().isEmpty())
                        beverage.addElement(add);
                    break;
                case 2:
                    ingredients = customersIngredientsChoice();
                    Boil boil = new Boil(ingredients);
                    if (!boil.getIngredients().isEmpty())
                        beverage.addElement(boil);
                    break;
                case 3:
                    ingredients = customersIngredientsChoice();
                    Grind grind = new Grind(ingredients);
                    if (!grind.getIngredients().isEmpty())
                        beverage.addElement(grind);
                    break;
                case 4:
                    ingredients = customersIngredientsChoice();
                    Mix mix = new Mix(ingredients);
                    if (!mix.getIngredients().isEmpty())
                        beverage.addElement(mix);
                    break;
                case 5:
                    ingredients = customersIngredientsChoice();
                    Pour pour = new Pour(ingredients);
                    if (!pour.getIngredients().isEmpty())
                        beverage.addElement(pour);
                    break;
                case 6:
                    ingredients = customersIngredientsChoice();
                    Shake shake = new Shake(ingredients);
                    if (!shake.getIngredients().isEmpty())
                        beverage.addElement(shake);
                    break;
                default:
                    System.out.println(menuHelper.errorChoice());
                    continue;
            }
            
            boolean continueAddingActions;
            while (true) {
                System.out.println(menuHelper.stringSeparator());
                System.out.println("Желаете ли вы добавить еще одно действие (да/нет)?");
                String choiceAdd = input.inputString();

                if (choiceAdd.equalsIgnoreCase("да") || choiceAdd.equalsIgnoreCase("д") ||
                        choiceAdd.equalsIgnoreCase("yes") || choiceAdd.equalsIgnoreCase("y")) {
                    continueAddingActions = true;
                    break;
                }
                else if (choiceAdd.equalsIgnoreCase("нет") || choiceAdd.equalsIgnoreCase("н") ||
                        choiceAdd.equalsIgnoreCase("no") || choiceAdd.equalsIgnoreCase("n")) {
                    continueAddingActions = false;
                    break;
                }
                else {
                    System.out.println(menuHelper.errorChoice());
                    continue;
                }
            }

            if (!continueAddingActions) {
                break;
            }
        }
    }

    private void printBeveragesList(boolean numerable, boolean withExit) {
        if (!numerable) {
            for (Beverage beverage : dataBase.getBeverages()) {
                System.out.println(beverage.toString());
            }
        }
        else {
            int num = 1;
            for (Beverage beverage : dataBase.getBeverages()) {
                System.out.println(num++ + ". " + beverage.toString());
            }
            if (withExit) System.out.println(num + ". Назад");
        }

        return;
    }

    private List<Ingredient> customersIngredientsChoice() {
        System.out.println(menuHelper.stringSeparator());
        System.out.println("1. Вода");
        System.out.println("2. Кофейное зерно");
        System.out.println("3. Лед");
        System.out.println("4. Молоко");
        System.out.println("5. Сироп");

        List<Ingredient> ingredients = new ArrayList<>();
        while (true) {
            System.out.println(menuHelper.stringSeparator());
            System.out.print("Выберите ингредиент: ");
            int ingredientChoice = input.inputInt();

            System.out.println(menuHelper.stringSeparator());
            System.out.print("Введите количество (в граммах): ");
            double netWeigth = input.inputDouble();

            switch (ingredientChoice) {
                case 1:
                    ingredients.add(new Water(netWeigth));
                    break;
                case 2:
                    ingredients.add(new CoffeeBean(netWeigth));
                    break;
                case 3:
                    ingredients.add(new Ice(netWeigth));
                    break;
                case 4:
                    ingredients.add(new Milk(netWeigth));
                    break;
                case 5:
                    ingredients.add(new Syrup(netWeigth));
                    break;
                default:
                    System.out.println(menuHelper.errorChoice());
                    continue;
            }

            boolean continueAddingIngredients;
            while (true) {
                System.out.println(menuHelper.stringSeparator());
                System.out.println("Желаете ли вы добавить еще один ингредиент (да/нет)?");
                String choice = input.inputString();

                if (choice.equalsIgnoreCase("да") || choice.equalsIgnoreCase("д") ||
                        choice.equalsIgnoreCase("yes") || choice.equalsIgnoreCase("y")) {
                    continueAddingIngredients = true;
                    break;
                }
                else if (choice.equalsIgnoreCase("нет") || choice.equalsIgnoreCase("н") ||
                        choice.equalsIgnoreCase("no") || choice.equalsIgnoreCase("n")) {
                    continueAddingIngredients = false;
                    break;
                }
                else {
                    System.out.println(menuHelper.errorChoice());
                    continue;
                }
            }

            if (!continueAddingIngredients) {
                break;
            }
        }

        return ingredients;
    }
}
