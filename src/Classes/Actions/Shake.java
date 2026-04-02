package Classes.Actions;

import java.util.List;

import Classes.Abstract.Action;
import Classes.Abstract.Ingredient;
import Classes.Ingredients.Milk;
import Interfaces.IElement;

public class Shake extends Action {
    public Shake(List<IElement> elements) {
        super("Взбить", elements);
    }

    @Override
    protected boolean isCompatible(Ingredient ingredient) {
        return ingredient instanceof Milk;
    }

    @Override
    public String execute() {
        return "Взбить";
    }
}