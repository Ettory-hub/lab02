package com.uconn.pizza;

public abstract class BasePizza implements Pizza {
    protected final String name;
    protected final boolean glutenFree;

    protected BasePizza(String name, boolean glutenFree) {
        this.name = name;
        this.glutenFree = glutenFree;
    }

    @Override public String getName() { return name; }

    @Override public void prepare() {
        System.out.println("Preparing " + name + (glutenFree ? " (gluten-free dough)" : " (regular dough)"));
    }
    @Override public void bake() { System.out.println("Baking " + name + " at 475°F for 12 minutes"); }
    @Override public void cut()  { System.out.println("Cutting " + name + " into 8 slices"); }
    @Override public void box()  { System.out.println("Boxing " + name + " in CT pizza box"); }
}