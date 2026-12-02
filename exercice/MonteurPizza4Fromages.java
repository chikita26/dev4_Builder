package exemple.model;

public class MonteurPizza4Fromages extends MonteurPizza {
    public void monterPate() {
        pizza.setPate("fine");
    }
    public void monterSauce() {
        pizza.setSauce("blanche");
    }
    public void monterGarniture() {
        pizza.setGarniture("aucune");
    }
    public void monterFromage() {
        pizza.setFromage("chèvre+emmental+bleu+mozzarella");
    }
}