package com.pizza;

public class PizzaStore
{
    private PizzaFactory factory; 
    public PizzaStore(PizzaFactory factory)
    {
        this.factory = factory;
    }

    public Pizza orderTime(String type)
    {
        Pizza pizza = factory.createPizza(type);
        if(pizza != null)
        {
            pizza.prepare();
            pizza.bake();
            pizza.cut();
            pizza.box();
        }
        return pizza;

    }
}