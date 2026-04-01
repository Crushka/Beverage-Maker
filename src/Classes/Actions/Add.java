package Classes.Actions;

import java.util.List;

import Classes.Abstract.Action;
import Classes.Abstract.Ingredient;

public class Add extends Action {
    public Add(List<Ingredient> ingredients) {
        super("Добавить", ingredients);
    }
    @Override
    public String execute() {
        return "Добавить";
    }
}
