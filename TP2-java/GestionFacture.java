public class GestionFacture {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Utilisation : java GestionFacture <produit> <prix_unitaire> <quantite>");
            return;
        }

        String nomProduit = args[0];
        double prixUnitaire = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);

        double montantTotal = prixUnitaire * quantite;

        System.out.println("Produit : " + nomProduit);
        System.out.println("Prix unitaire : " + prixUnitaire);
        System.out.println("Quantité : " + quantite);
        System.out.println("Montant total : " + montantTotal);
    }
}
