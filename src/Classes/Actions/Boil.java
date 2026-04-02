package Classes.Actions;

import java.util.List;

import Classes.Abstract.Action;
import Classes.Abstract.Ingredient;
import Classes.Ingredients.Milk;
import Classes.Ingredients.Water;
import Interfaces.IElement;

public class Boil extends Action {
    public Boil(List<IElement> elements) {
        super("Вскипятить", elements);
    }

    @Override
    protected boolean isCompatible(Ingredient ingredient) {
        return (ingredient instanceof Water || ingredient instanceof Milk);
    }

    @Override
    public String execute() {
        return "Вскипятить";
    }
}