package Classes.Actions;

import java.util.List;

import Classes.Abstract.Action;
import Interfaces.IElement;

public class Mix extends Action {
    public Mix(List<IElement> elements) {
        super("Перемешать", elements);
    }

    @Override
    public String execute() {
        return "Перемешать";
    }
}