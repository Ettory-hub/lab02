# Lab 2 – Pizza Factory

**Name:** Ettory Mergal Souza  
**Netid:** ems23015  

---

## Objective
The purpose of this lab was to implement the **Factory Design Pattern** in Java by building a Pizza Store.  
I created a `SimplePizzaFactory`, multiple pizza classes (`Cheese`, `Greek`, `Pepperoni`, `GlutenFree`), and a `PizzaStore` that uses the factory.  
I also demonstrated the **Liskov Substitution Principle (LSP)** and wrote unit tests using JUnit4.

---

## What I Did
- Created a `Pizza` interface and a `BasePizza` abstract class.
- Implemented four concrete pizzas:
  - `CheesePizza`
  - `GreekPizza` (custom cut method)
  - `PepperoniPizza`
  - `GlutenFreePizza`
- Implemented `SimplePizzaFactory` with `createPizza()` methods.
- Built `PizzaStore` to order pizzas using the factory.
- Added `Main.java` for a demo run.
- Set up **JUnit 4.13.2** and **Hamcrest 1.3** jars in `lib/`.
- Wrote tests:
  - `PizzaFactoryTest` (factory creation correctness)
  - `LiskovSubstitutionTest` (LSP demonstration)

---

## Demo
To run the program:

```bash
# compile non-test files
javac com/uconn/pizza/!(*Test).java

# run demo
java com.uconn.pizza.Main
