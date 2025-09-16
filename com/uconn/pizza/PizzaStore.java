package com.uconn.pizza;

public class PizzaStore {
    private final SimplePizzaFactory factory;
    public PizzaStore(SimplePizzaFactory factory) { this.factory = factory; }

    public Pizza orderPizza(PizzaType type) {
        Pizza p = factory.createPizza(type);
        runPipeline(p);
        return p;
    }
    public Pizza orderPizza(PizzaType type, boolean glutenFree) {
        Pizza p = factory.createPizza(type, glutenFree);
        runPipeline(p);
        return p;
    }
    private void runPipeline(Pizza p) {
        p.prepare(); p.bake(); p.cut(); p.box();
        System.out.println("Order complete: " + p.getName());
    }
}
