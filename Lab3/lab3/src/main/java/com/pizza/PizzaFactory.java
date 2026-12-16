package com.pizza;

public class PizzaFactory
{
    public Pizza createPizza(String type)
    {
        Pizza pizza = null;

        if(type.equals("cheese"))
        {
            pizza = new CheesePizza();
        }
        else if(type.equals("gluten free"))
        {
            pizza = new GlutenFreePizza();
        }
        else if(type.equals("greek"))
        {
            pizza = new GreekPizza();
        }
        else if(type.equals("peperoni"))
        {
            pizza = new PeperoniPizza();
        }
        return pizza;
    }



}