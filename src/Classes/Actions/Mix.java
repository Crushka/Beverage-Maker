package Classes.Actions;

import java.util.List;

import Classes.Abstract.Action;
import Classes.Abstract.Ingredient;

public class Mix extends Action {
    public Mix(List<Ingredient> ingredients) {
        super("Перемешать", ingredients);
    }

    @Override
    public String execute() {
        return "Перемешать";
    }
}
