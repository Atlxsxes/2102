package com.pizza;


public class GreekPizza extends Pizza
{
    private String greekIngrediants;
    public GreekPizza()
    {
        this.greekIngrediants = "Olives, tomatoes and oregano";
        

    }
    @Override 
    void prepare()
    {
        System.out.println("Preparing the greek pizza!");
        System.out.println("What ingrediants are in a greek pizza? " + greekIngrediants);

    }
    @Override 
    void bake()
    {
        System.out.println("Baking the greek pizza!");

    }
    @Override
    void cut()
    {
        System.out.println("Cutting the greek pizza!");


    }
    @Override 
    void box()
    {
        System.out.println("Boxing the greek pizza!");

    }

}
