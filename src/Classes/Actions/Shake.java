package Classes.Actions;

import java.util.List;

import Classes.Abstract.Action;
import Classes.Abstract.Ingredient;
import Classes.Ingredients.Milk;

public class Shake extends Action {
    public Shake(List<Ingredient> ingredients) {
        super("Взбить", ingredients);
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
