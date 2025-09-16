package com.uconn.pizza;

public class PepperoniPizza extends BasePizza {
    public PepperoniPizza(boolean gf) { super((gf ? "Gluten-Free " : "") + "Pepperoni Pizza", gf); }
}
