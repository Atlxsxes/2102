package com.pizza;


public class CheesePizza extends Pizza
{
    private String cheeseType;
    public CheesePizza()
    {
        this.cheeseType = "Mozzarella";
        

    }
    @Override 
    void prepare()
    {
        System.out.println("Preparing the cheese pizza!");
        System.out.println("The type of cheese in this pizza is " + cheeseType);

    }
    @Override 
    void bake()
    {
        System.out.println("Baking the cheese pizza!");

    }
    @Override
    void cut()
    {
        System.out.println("Cutting the cheese pizza!");


    }
    @Override 
    void box()
    {
        System.out.println("Boxing the cheese pizza!");

    }


}
