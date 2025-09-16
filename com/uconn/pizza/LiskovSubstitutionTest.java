package com.uconn.pizza;

import org.junit.Test;

public class LiskovSubstitutionTest {
    private void process(Pizza p) {
        p.prepare(); p.bake(); p.cut(); p.box();
    }

    @Test public void allSubtypesWorkWherePizzaExpected() {
        Pizza[] arr = new Pizza[] {
            new CheesePizza(false),
            new GreekPizza(true),
            new PepperoniPizza(false),
            new GlutenFreePizza()
        };
        for (Pizza p : arr) { process(p); }
        // If no exceptions, LSP satisfied in this pipeline.
    }
}
