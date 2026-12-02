package ca.uqam.mgl7460_263.etude_cas.types;

import java.util.Iterator;

public interface Facture {

    /**
     * Les lignes de la Facture comportent [ Produit, Quantité, Prix unitaire, Prix total]
     * @param produit
     * @param quantite
     * @param prixUnitaire
     * @param prixTotal
     */
    public static record LigneFacture(Produit produit, int quantite, float prixUnitaire, float prixTotal) {}

    /**
     * la commande correspondante
     * @return
     */
    public Commande getCommande();

    /**
     * Le montant de la facture, en tenant compte de la réduction par
     * rapport au prix de liste, et des deux taxes
     * @return
     */
    public float getMontant();

    /**
     * Le taux de réduction de cette facture par rapport au prix de liste
     * @return
     */
    public float getTauxReduction();

    /**
     * Modifier le taux de réduction
     * @param tauxReduction
     */
    public void setTauxReduction(float tauxReduction);

    /**
     * Retourne un boolean pour indiquer si le montant de la facture est à jour.
     * Plusieurs changements peuvent "invalider" le montant: a) modification du taux
     * de réduction, et b) des modifications dans la commande originale (ajout
     * ou retrait de produits, modification des quantités initiales).
     * @return
     */
    public boolean factureAJour();

    /**
     * Méthode utilitaire pour ajouter une LigneFacture après création de la facture.
     * Si la méthode à appeler, si l'on a ajouté une ligne produit à la commande
     * depuis la génération de la facture.
     *
     * @param ligneFacture
     */
    public void ajouterLigneFacture(LigneFacture ligneFacture);

    /**
     * retrait d'une ligne facture. C'est la méthode à appeler si l'on a retirer
     * une ligne produit de la commande correspondante depuis la génération
     * initiale de la facture.
     * @param ligneFacture
     */
    public void retirerLigneFacture(LigneFacture ligneFacture);

    /**
     * La méthode à appeler pour dire que le montant de la facture--si jamais il avait été calculé--
     * n'est plus à jour.
     */
    public void invalideMontantFacture();

    /**
     * Retourner le contenu de la facture
     * @return
     */
    public Iterator<LigneFacture> getLignesFacture();

    /**
     * Méthode pour signaler un paiement. Cette méthode ne fait que modifier le solde à payer
     * (solde).
     * @param paiement
     */
    public void effectuerPaiement (float paiement);

    /**
     * Pour vérifier si la facture a été payée au complet, auquel cas on
     * génère un bon de livraison.
     * @return
     */
    public boolean facturePayee();

    /**
     * Retourne la somme des paiements effectués à date
     * @return
     */
    public float getTotalPaiements();
}
