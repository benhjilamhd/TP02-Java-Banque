package tp02;

public class TestBanque {
    public static void main(String[] args) {
        Banque marocBank = new Banque("MarocBank", 1500);

        CompteBancaire c1 = new CompteBancaire("Ahmed", 1000, 500);
        CompteBancaire c2 = new CompteBancaire("Sara", 2000, 200);
        CompteBancaire c3 = new CompteBancaire("Yassine", 500, 100);

        marocBank.ajouterCompte(c1);
        marocBank.ajouterCompte(c2);
        marocBank.ajouterCompte(c3);

        c1.deposer(500);
        c1.retirer(200);
        c2.virement(c3, 300);

        marocBank.afficherTous();
    }
}