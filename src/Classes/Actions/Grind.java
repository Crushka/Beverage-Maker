package Classes.Actions;

import java.util.List;

import Classes.Abstract.Action;
import Classes.Abstract.Ingredient;
import Classes.Ingredients.CoffeeBean;
import Interfaces.IElement;

public class Grind extends Action {
    public Grind(List<IElement> elements) {
        super("Перемолоть", elements);
    }

    @Override
    public boolean isCompatible(Ingredient ingredient) {
        return ingredient instanceof CoffeeBean;
    }

    @Override
    public String execute() {
        return "Перемолоть";
    }
}