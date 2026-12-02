package exemple.model;

public class MonteurPizzaReine extends MonteurPizza {
    public void monterPate() { 
        pizza.setPate("croisée"); 
    }
    public void monterSauce() { 
        pizza.setSauce("douce"); 
    }
    public void monterGarniture() {
        pizza.setGarniture("jambon+champignon"); 
    }
    public void monterFromage() { // Mon Ajout
        pizza.setFromage("mozzarella"); 
    }
}