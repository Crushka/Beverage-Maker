package Classes;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

import Interfaces.IElement;

public class Beverage {
    private List<IElement> elements = new ArrayList<>();
    private String name;

    public Beverage(String name) {
        this.name = name;
    }
    
    public void addElement(IElement element) {
        if (elements.size() == 10) {
            System.out.println("Нельзя добавить больше 10 элементов!");
            return;
        }
        elements.add(element);
    }
    public void delElement(IElement element) {
        if (elements.size() == 1) {
            System.out.println("Удалить последний элемент нельзя!");
            return;
        }
        elements.remove(element);
    }
    public void changeElement(IElement elementToChange, IElement elementToPlace) {
        int index = elements.indexOf(elementToChange);
        elements.set(index, elementToPlace);
    }
    public List<IElement> getElements() {
        return Collections.unmodifiableList(elements);
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Напиток: ").append(name).append("\n");
        sb.append("Действия:").append("\n");

        if (elements.isEmpty()) {
            sb.append("    ").append("Нет шагов");
        }
        else {
            int num = 1;
            for (IElement element : elements) {
                sb.append("    ").append(num++).append(". ").append(element.describe()).append("\n");
            }
        }

        return sb.toString();
    }
}
