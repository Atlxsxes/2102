package com.pizza;


public class GlutenFreePizza extends Pizza
{
    private String isGluten;
    private boolean noContamination;
    public GlutenFreePizza()
    {
        this.isGluten = "Yes, this pizza is gluten free!";
        this.noContamination = true;
        

    }
    @Override 
    void prepare()
    {
        System.out.println("Preparing the gluten free pizza!");
        System.out.println("Are you sure this pizza is gluten free? " + isGluten);
        System.out.println("Is the pizza safe to eat? " + noContamination);

    }
    @Override 
    void bake()
    {
        System.out.println("Baking the gluten free pizza!");
        System.out.println("Is the pizza safe to eat? " + noContamination);

    }
    @Override
    void cut()
    {
        System.out.println("Cutting the gluten free pizza!");
        System.out.println("Is the pizza safe to eat? " + noContamination);


    }
    @Override 
    void box()
    {
        System.out.println("Boxing the gluten free pizza!");
        System.out.println("Is the pizza safe to eat? " + noContamination);

    }

}
