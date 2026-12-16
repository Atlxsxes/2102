package com.pizza;


public class PeperoniPizza extends Pizza
{
    private String peperoniQuality;
    public PeperoniPizza()
    {
        this.peperoniQuality = "Good peperoni!";
        

    }
    @Override 
    void prepare()
    {
        System.out.println("Preparing the peperoni pizza!");
        System.out.println("Is the peperoni good? " + peperoniQuality);

    }
    @Override 
    void bake()
    {
        System.out.println("Baking the peperoni pizza!");

    }
    @Override
    void cut()
    {
        System.out.println("Cutting the peperoni pizza!");


    }
    @Override 
    void box()
    {
        System.out.println("Boxing the peperoni pizza!");

    }

}
