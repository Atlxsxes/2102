package Lab2.c;

public class Main 
{
    public static void main(String[] args)
    {
        PizzaFactory factory = new PizzaFactory();
        PizzaStore store = new PizzaStore(factory);

        System.out.println("One cheese pizza please.");
        store.orderTime("cheese");

        System.out.println("One gluten free pizza please.");
        store.orderTime("gluten free");

        System.out.println("One greek pizza please.");
        store.orderTime("greek");

        System.out.println("One peperoni pizza please.");
        store.orderTime("peperoni");

    }

    
}
