package exemple.model;

public class Pizza {
    private String pate = "";
    private String sauce = "";
    private String garniture = "";
    private String fromage = ""; // Mon Ajout

    public void setPate(String pate) { this.pate = pate; }
    public void setSauce(String sauce) { this.sauce = sauce; }
    public void setGarniture(String garniture) { this.garniture = garniture; }
    public void setFromage(String fromage) { this.fromage = fromage; } // Mon Ajout

    public void print() {
        System.out.println(this.toString());
        System.out.println("Pate = " + this.pate + "\n Sauce = " + this.sauce +
                "\n Garniture = " + this.garniture + "\n Fromage = " + this.fromage); // Mon Ajout dans le print
    }
}