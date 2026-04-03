package tp02;

public class CompteBancaire {
    private int numero;
    private String titulaire;
    private double solde;
    private double decouvertAutorise;
    private static int nbComptes = 0;
    private static double tauxInteretAnnuel = 0.03;

    public CompteBancaire() {
        this.numero = ++nbComptes;
        this.titulaire = "Inconnu";
        this.solde = 0.0;
        this.decouvertAutorise = 0.0;
    }

    public CompteBancaire(String titulaire, double soldeInitial, double decouvert) {
        this.numero = ++nbComptes;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
        this.decouvertAutorise = decouvert;
    }

    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
        }
    }

    public void retirer(double montant) {
        if (montant > 0 && (solde + decouvertAutorise) >= montant) {
            solde -= montant;
        } else {
            System.out.println("Retrait impossible : solde insuffisant.");
        }
    }

    public void virement(CompteBancaire destinataire, double montant) {
        if (montant > 0 && (solde + decouvertAutorise) >= montant) {
            this.retirer(montant);
            destinataire.deposer(montant);
        } else {
            System.out.println("Virement impossible : montant ou solde insuffisant.");
        }
    }

    public double calculerSoldeAvecInterets() {
        solde += solde * tauxInteretAnnuel;
        return solde;
    }

    public double calculerSoldeAvecInterets(double bonus) {
        solde += solde * (tauxInteretAnnuel + bonus);
        return solde;
    }

    public static int getNbComptes() {
        return nbComptes;
    }

    public static double getTauxInteretAnnuel() {
        return tauxInteretAnnuel;
    }

    public static void setTauxInteretAnnuel(double taux) {
        tauxInteretAnnuel = taux;
    }

    public void afficher() {
        System.out.println("Compte N°: " + numero + " | Titulaire: " + titulaire + 
                           " | Solde: " + solde + " MAD | Découvert: " + decouvertAutorise);
    }
}