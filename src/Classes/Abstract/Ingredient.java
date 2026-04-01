package Classes.Abstract;

import Interfaces.IElement;

public abstract class Ingredient implements IElement {
    private String name;
    private double netWeight;

    protected Ingredient(double netWeight, String name) {
        this.netWeight = netWeight;
        this.name = name;
    }

    public String describe() {
        return name + " (" + netWeight + "г.)";
    }
    public double getNetWeight() {
        return netWeight;
    }
}
