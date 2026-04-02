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
        System.out.println("1. Изменить элемент в напитке");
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
            System.out.print("Введите номер элемента к изменению: ");
            int choice = input.inputInt();

            if (choice > beverage.getElements().size()) {
                System.out.println(menuHelper.errorChoice());
                continue;
            }

            element = beverage.getElements().get(choice - 1);
            break;
        }

        IElement newElement = buildActionMenu();
        if (newElement != null) {
            beverage.changeElement(element, newElement);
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
    }

    private void addElementToBeverage(Beverage beverage) {
        while (true) {
            IElement newElement = buildActionMenu();
            if (newElement != null) {
                beverage.addElement(newElement);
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
                } else if (choiceAdd.equalsIgnoreCase("нет") || choiceAdd.equalsIgnoreCase("н") ||
                        choiceAdd.equalsIgnoreCase("no") || choiceAdd.equalsIgnoreCase("n")) {
                    continueAddingActions = false;
                    break;
                } else {
                    System.out.println(menuHelper.errorChoice());
                }
            }

            if (!continueAddingActions) {
                break;
            }
        }
    }

    /**
     * Показывает меню выбора действия, возвращает построенный IElement (Action).
     * Возвращает null, если ничего не было создано.
     */
    private IElement buildActionMenu() {
        System.out.println(menuHelper.stringSeparator());
        System.out.println("Выберите действие:");
        System.out.println("1. Добавить");
        System.out.println("2. Вскипятить");
        System.out.println("3. Перемолоть");
        System.out.println("4. Перемешать");
        System.out.println("5. Пролить");
        System.out.println("6. Взбить");

        while (true) {
            System.out.println(menuHelper.stringSeparator());
            System.out.print("Введите номер: ");
            int choice = input.inputInt();

            List<IElement> elements = collectElements();

            switch (choice) {
                case 1: {
                    Add add = new Add(elements);
                    if (!add.getElements().isEmpty()) return add;
                    System.out.println("Не удалось создать действие - нет подходящих элементов.");
                    return null;
                }
                case 2: {
                    Boil boil = new Boil(elements);
                    if (!boil.getElements().isEmpty()) return boil;
                    System.out.println("Не удалось создать действие - нет подходящих элементов.");
                    return null;
                }
                case 3: {
                    Grind grind = new Grind(elements);
                    if (!grind.getElements().isEmpty()) return grind;
                    System.out.println("Не удалось создать действие - нет подходящих элементов.");
                    return null;
                }
                case 4: {
                    Mix mix = new Mix(elements);
                    if (!mix.getElements().isEmpty()) return mix;
                    System.out.println("Не удалось создать действие - нет подходящих элементов.");
                    return null;
                }
                case 5: {
                    Pour pour = new Pour(elements);
                    if (!pour.getElements().isEmpty()) return pour;
                    System.out.println("Не удалось создать действие - нет подходящих элементов.");
                    return null;
                }
                case 6: {
                    Shake shake = new Shake(elements);
                    if (!shake.getElements().isEmpty()) return shake;
                    System.out.println("Не удалось создать действие - нет подходящих элементов.");
                    return null;
                }
                default:
                    System.out.println(menuHelper.errorChoice());
            }
        }
    }

    /**
     * Собирает список IElement для передачи в Action.
     * Пользователь может добавить как простой Ingredient, так и другое Action (вложенное).
     */
    private List<IElement> collectElements() {
        List<IElement> result = new ArrayList<>();

        while (true) {
            System.out.println(menuHelper.stringSeparator());
            System.out.println("Что добавить как элемент?");
            System.out.println("1. Ингредиент");
            System.out.println("2. Вложенное действие (результат другого действия)");

            System.out.println(menuHelper.stringSeparator());
            System.out.print("Введите номер: ");
            int typeChoice = input.inputInt();

            if (typeChoice == 1) {
                Ingredient ingredient = chooseIngredient();
                if (ingredient != null) {
                    result.add(ingredient);
                }
            } else if (typeChoice == 2) {
                System.out.println("Создайте вложенное действие:");
                IElement nested = buildActionMenu();
                if (nested != null) {
                    result.add(nested);
                }
            } else {
                System.out.println(menuHelper.errorChoice());
                continue;
            }

            boolean continueAdding;
            while (true) {
                System.out.println(menuHelper.stringSeparator());
                System.out.println("Добавить ещё один элемент? (да/нет)");
                String answer = input.inputString();

                if (answer.equalsIgnoreCase("да") || answer.equalsIgnoreCase("д") ||
                        answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("y")) {
                    continueAdding = true;
                    break;
                } else if (answer.equalsIgnoreCase("нет") || answer.equalsIgnoreCase("н") ||
                        answer.equalsIgnoreCase("no") || answer.equalsIgnoreCase("n")) {
                    continueAdding = false;
                    break;
                } else {
                    System.out.println(menuHelper.errorChoice());
                }
            }

            if (!continueAdding) break;
        }

        return result;
    }

    /**
     * Пользователь выбирает конкретный ингредиент и его количество.
     */
    private Ingredient chooseIngredient() {
        System.out.println(menuHelper.stringSeparator());
        System.out.println("1. Вода");
        System.out.println("2. Кофейное зерно");
        System.out.println("3. Лед");
        System.out.println("4. Молоко");
        System.out.println("5. Сироп");

        while (true) {
            System.out.println(menuHelper.stringSeparator());
            System.out.print("Выберите ингредиент: ");
            int ingredientChoice = input.inputInt();

            System.out.print("Введите количество (в граммах): ");
            double netWeight = input.inputDouble();

            switch (ingredientChoice) {
                case 1: return new Water(netWeight);
                case 2: return new CoffeeBean(netWeight);
                case 3: return new Ice(netWeight);
                case 4: return new Milk(netWeight);
                case 5: return new Syrup(netWeight);
                default:
                    System.out.println(menuHelper.errorChoice());
            }
        }
    }

    private void printBeveragesList(boolean numerable, boolean withExit) {
        if (!numerable) {
            for (Beverage beverage : dataBase.getBeverages()) {
                System.out.println(beverage.toString());
            }
        } else {
            int num = 1;
            for (Beverage beverage : dataBase.getBeverages()) {
                System.out.println(num++ + ". " + beverage.toString());
            }
            if (withExit) System.out.println(num + ". Назад");
        }
    }
}