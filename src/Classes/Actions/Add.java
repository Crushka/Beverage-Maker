package Classes.Actions;

import java.util.List;

import Classes.Abstract.Action;
import Interfaces.IElement;

public class Add extends Action {
    public Add(List<IElement> elements) {
        super("Добавить", elements);
    }

    @Override
    public String execute() {
        return "Добавить";
    }
}