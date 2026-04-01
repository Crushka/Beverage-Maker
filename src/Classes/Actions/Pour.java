package Classes.Actions;

import java.util.List;

import Classes.Abstract.Action;
import Classes.Abstract.Ingredient;
import Classes.Ingredients.Water;

public class Pour extends Action {
    public Pour(List<Ingredient> ingredients) {
        super("Пролить", ingredients);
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
