package exemple.model;

public class MonteurPizzaPiquante extends MonteurPizza {
    public void monterPate() {
        pizza.setPate("feuilletée");
    }
    public void monterSauce() {
        pizza.setSauce("piquante");
    }
    public void monterGarniture() {
        pizza.setGarniture("pepperoni+salami");
    }
    public void monterFromage() { // Mon Ajout
        pizza.setFromage("cheddar épicé");
    }
}