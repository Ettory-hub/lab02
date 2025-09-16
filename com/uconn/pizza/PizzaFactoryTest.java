package com.uconn.pizza;

import org.junit.Test;
import static org.junit.Assert.*; 

public class PizzaFactoryTest {
    @Test public void createsCheese() {
        SimplePizzaFactory f = new SimplePizzaFactory();
        Pizza p = f.createPizza(PizzaType.CHEESE);
        assertTrue(p instanceof CheesePizza);
        assertEquals("Cheese Pizza", p.getName());
    }

    @Test public void createsGlutenFreeVariant() {
        SimplePizzaFactory f = new SimplePizzaFactory();
        Pizza p = f.createPizza(PizzaType.PEPPERONI, true);
        assertTrue(p instanceof PepperoniPizza);
        assertEquals("Gluten-Free Pepperoni Pizza", p.getName());
    }

    @Test public void createsDedicatedGF() {
        SimplePizzaFactory f = new SimplePizzaFactory();
        Pizza p = f.createPizza(PizzaType.GLUTEN_FREE);
        assertTrue(p instanceof GlutenFreePizza);
        assertEquals("Gluten-Free Cheese Pizza", p.getName());
    }
}
