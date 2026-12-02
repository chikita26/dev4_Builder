package exemple.model;

public class Directeur {

    // construire pizza reine
    public Pizza construirePizzaReine() {
        MonteurPizza pizzaReine = new MonteurPizzaReine();
        return pizzaReine.getPizza();
    }

    // construire pizza Piquante
    public Pizza construirePizzaPiquante() {
        MonteurPizza pizzap = new MonteurPizzaPiquante();
        return pizzap.getPizza();
    }

    // MON AJOUT : construire pizza 4 fromages
    public Pizza construirePizza4Fromages() {
        MonteurPizza pizza4F = new MonteurPizza4Fromages();
        return pizza4F.getPizza();
    }
}