package com.uconn.pizza;

public class SimplePizzaFactory {
    public Pizza createPizza(PizzaType type) {
        return createPizza(type, false);
    }
    public Pizza createPizza(PizzaType type, boolean glutenFree) {
        switch (type) {
            case CHEESE:    return new CheesePizza(glutenFree);
            case GREEK:     return new GreekPizza(glutenFree);
            case PEPPERONI: return new PepperoniPizza(glutenFree);
            case GLUTEN_FREE: return new GlutenFreePizza();
            default: throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}
