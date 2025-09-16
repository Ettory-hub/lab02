package com.uconn.pizza;

public class CheesePizza extends BasePizza {
    public CheesePizza(boolean gf) { super((gf ? "Gluten-Free " : "") + "Cheese Pizza", gf); }
}
