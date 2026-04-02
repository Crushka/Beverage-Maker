package Classes.Abstract;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import Interfaces.IElement;

public abstract class Action implements IElement {
    private List<IElement> elements = new ArrayList<>();

    public Action(String name, List<IElement> elements) {
        if (elements == null) {
            return;
        }
        for (IElement element : elements) {
            if (isCompatibleElement(element)) {
                this.elements.add(element);
            } else {
                System.out.println("Нельзя выполнить [" + name + "] для [" + element.describe() + "]!");
            }
        }
    }

    private List<Ingredient> extractLeafIngredients(IElement element) {
        List<Ingredient> result = new ArrayList<>();
        if (element instanceof Ingredient) {
            result.add((Ingredient) element);
        } else if (element instanceof Action) {
            for (IElement child : ((Action) element).getElements()) {
                result.addAll(extractLeafIngredients(child));
            }
        }
        return result;
    }

    private boolean isCompatibleElement(IElement element) {
        List<Ingredient> leaves = extractLeafIngredients(element);
        if (leaves.isEmpty()) {
            return false;
        }
        for (Ingredient leaf : leaves) {
            if (!isCompatible(leaf)) {
                return false;
            }
        }
        return true;
    }

    protected boolean isCompatible(Ingredient ingredient) {
        return true;
    }

    public List<IElement> getElements() {
        return Collections.unmodifiableList(elements);
    }

    public abstract String execute();

    @Override
    public String describe() {
        StringBuilder sb = new StringBuilder();
        sb.append(execute()).append(": ");
        if (!elements.isEmpty()) {
            for (IElement element : elements) {
                sb.append(element.describe()).append(" ");
            }
        } else {
            sb.append("Элементов для [").append(execute()).append("] нет!");
        }
        return sb.toString();
    }
}