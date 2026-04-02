package Classes.Actions;

import java.util.List;

import Classes.Abstract.Action;
import Classes.Abstract.Ingredient;
import Classes.Ingredients.Water;
import Interfaces.IElement;

public class Pour extends Action {
    public Pour(List<IElement> elements) {
        super("Пролить", elements);
    }

    @Override
    protected boolean isCompatible(Ingredient ingredient) {
        return ingredient instanceof Water;
    }

    @Override
    public String execute() {
        return "Пролить";
    }
}