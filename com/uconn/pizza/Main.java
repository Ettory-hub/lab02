package com.uconn.pizza;

public class Main {
    public static void main(String[] args) {
        PizzaStore store = new PizzaStore(new SimplePizzaFactory());
        store.orderPizza(PizzaType.CHEESE);
        System.out.println("----");
        store.orderPizza(PizzaType.GREEK, true);
        System.out.println("----");
        store.orderPizza(PizzaType.PEPPERONI);
        System.out.println("----");
        store.orderPizza(PizzaType.GLUTEN_FREE);
    }
}
