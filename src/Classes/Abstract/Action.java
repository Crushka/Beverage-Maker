package Classes.Abstract;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import Classes.Ingredients.*;

import Interfaces.IElement;

public abstract class Action implements IElement {
    private List<Ingredient> ingredients = new ArrayList<>();

    public Action(String name, List<Ingredient> ingredients) {
        if (ingredients == null) {
            return;
        }
        for (Ingredient ingredient : ingredients) {
            if (isCompatible(ingredient)) {
                addOrMergeIngredient(ingredient);
            }
            else {
                System.out.println("Нельзя выполнить [" + name + "] для [" + ingredient.describe() + "]!");
            }
        }
    }

    private void addOrMergeIngredient(Ingredient newIngredient) {
        for (int i = 0; i < ingredients.size(); i++) {
            Ingredient existing = ingredients.get(i);
            if (existing.getClass() == newIngredient.getClass()) {
                double totalWeight = existing.getNetWeight() + newIngredient.getNetWeight();
                Ingredient merged = createMergedIngredient(existing, totalWeight);
                ingredients.set(i, merged);
                return;
            }
        }
        ingredients.add(newIngredient);
    }

    private Ingredient createMergedIngredient(Ingredient template, double totalWeight) {
        if (template instanceof Water) {
            return new Water(totalWeight);
        } else if (template instanceof CoffeeBean) {
            return new CoffeeBean(totalWeight);
        } else if (template instanceof Ice) {
            return new Ice(totalWeight);
        } else if (template instanceof Milk) {
            return new Milk(totalWeight);
        } else if (template instanceof Syrup) {
            return new Syrup(totalWeight);
        }
        return template;
    }

    protected boolean isCompatible(Ingredient ingredient) {
        return true;
    }

    public List<Ingredient> getIngredients() {
        return Collections.unmodifiableList(ingredients);
    }
    public abstract String execute();

    public String describe() {
        StringBuilder sb = new StringBuilder();

        sb.append(execute()).append(": ");
        if (!ingredients.isEmpty()) {
            for (Ingredient ingredient : ingredients) {
                sb.append(ingredient.describe()).append(" ");
            }
        }
        else {
            sb.append("Ингредиентов для [").append(execute()).append("] нет!");
        }

        return sb.toString();
    }
}
