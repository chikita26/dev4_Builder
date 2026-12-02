package exemple.model;

public class Client {
    public static void main(String[] args) {
        Directeur directeur = new Directeur();

        // construire pizza reine
        System.out.println("....................Pizza Reine Fabriquée....................");
        directeur.construirePizzaReine().print();

        // construire pizza piquante
        System.out.println("....................Pizza Piquante Fabriquée....................");
        directeur.construirePizzaPiquante().print();

        // MON AJOUT : construire pizza 4 fromages
        System.out.println("....................Pizza 4 Fromages Fabriquée....................");
        directeur.construirePizza4Fromages().print();
    }
}