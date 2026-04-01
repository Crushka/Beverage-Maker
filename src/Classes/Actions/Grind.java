package Classes.Actions;

import java.util.List;

import Classes.Abstract.Action;
import Classes.Abstract.Ingredient;
import Classes.Ingredients.CoffeeBean;

public class Grind extends Action {
    public Grind(List<Ingredient> ingredients) {
        super("Перемолоть", ingredients);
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
