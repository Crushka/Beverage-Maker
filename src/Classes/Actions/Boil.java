package Classes.Actions;

import java.util.List;

import Classes.Abstract.Action;
import Classes.Abstract.Ingredient;
import Classes.Ingredients.Milk;
import Classes.Ingredients.Water;

public class Boil extends Action {
    public Boil(List<Ingredient> ingredients) {
        super("Вскипятить", ingredients);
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
