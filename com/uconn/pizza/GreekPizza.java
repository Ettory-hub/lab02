package com.uconn.pizza;

public class GreekPizza extends BasePizza {
    public GreekPizza(boolean gf) { super((gf ? "Gluten-Free " : "") + "Greek Pizza", gf); }
    @Override public void cut() {
        System.out.println("Cutting " + name + " into square slices (party cut)");
    }
}
