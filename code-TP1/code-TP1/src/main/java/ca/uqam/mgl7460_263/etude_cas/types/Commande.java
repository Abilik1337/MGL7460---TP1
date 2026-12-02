package ca.uqam.mgl7460_263.etude_cas.types;

import java.util.Iterator;

public interface Commande {

    public static enum StatutCommande {EN_COURS, SOUMISE, LIVREE, ANNULEE}

    /**
     * retourne le numéro de commande
     * @return
     */
    public String getNumeroCommande();

    /**
     * retourne le client
     * @return
     */
    public Client getClient();

    /**
     * Retourne la liste de LigneProduit
     *
     * @return
     */
    public Iterator<LigneProduit> getLigneProduits();

    /**
     * ajoute produit en quantite à la commande
     * @param produit
     * @param quantite
     */
    public void ajouteProduit(Produit produit, int quantite);

    /**
     * retire le produit de la liste de produits commandés
     * @param produit
     */
    public void retireProduit(Produit produit);

    /**
     * Retourne le prix de liste avant taxes. C'est la somme des coûts des
     * lignes produits, définis comme le produit du prix de liste par la
     * quantité.
     *
     * @return
     */
    public float getPrixListeAvantTaxes();

    /**
     * retourne le prix de liste avec taxes. Ç'est le prix de liste avant taxes *
     * (1 + FabriqueEtudeCase.TAUX_TPS)*(1 + FabriqueEtudeCase.TAUX_TVQ)
     * @return
     */
    public float getPrixListeAvecTaxes();

    /**
     * Ça génère une facture en fonction de la commande, en utilisant
     * le prix de liste des produits. Ça crée l'objet facture
     * et établit la lien avec la commande dans les deux sens
     * @return
     */
    public Facture genererFacture();

    /**
     * retourne la facture associée à la commande--si une telle facture
     * a été générée.
     *
     * @return
     */
    public Facture getFacture();

    /**
     * Retourne les bons de livraisons associés à la commande. Une commande
     * peut donner lieu a plusieurs bons de livraisons si on a eu une rupture
     * de stock à un moment donné.
     *
     * @return
     */
    public Iterator<BonLivraison> getBonsLivraison();

    /**
     * Ajouter un bon de livraison à la liste des bons de livraisons de la commande
     * @param bonLivraison
     */
    public void ajouterBonLivraison(BonLivraison bonLivraison);

    /**
     * Retirer un bon de livraison.
     * @param bonLivraison
     */
    public void retirerBonLivraison(BonLivraison bonLivraison);

    /**
     * Générer un bon de livraison pour la commande
     * @return
     */
    public BonLivraison genererBonLivraison();

    /**
     * Cette méthode "soumet la commande", dont l'effet principal est de changer
     * son statut à "soumise", c qui permet de commencer à la traiter par
     * d'autres modules de l'application. C'est comme lorsqu'on appuie sur le
     * bouton "proceed to checkout"
     */
    public void soumettre();

    /**
     * retourne si la commande est soumise.
     * @return
     */
    public boolean soumise();

    /**
     * retourne le statut de la commande qui peut etre EN_COURS,
     * SOUMISE, LIVREE, et ANNULEE
     * @return
     */
    public StatutCommande getStatutCommande();

    /**
     * modifie le statut à nouveau, ce qui affecter la façon
     * dont on va réagir aux modifications qui vont l'affecter
     * @param nouveau
     */
    public void setStatutCommande(StatutCommande nouveau);
}
