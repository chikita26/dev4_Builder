package exemple.model;

public abstract class MonteurPizza {
    protected Pizza pizza = new Pizza();

    public Pizza getPizza() {
        // Appel des méthodes pour construire respectivement la pate, sauce, garniture et fromage
        monterPate();
        monterSauce();
        monterGarniture();
        return pizza;
    }
    
    public abstract void monterPate();
    public abstract void monterSauce();
    public abstract void monterGarniture();
}