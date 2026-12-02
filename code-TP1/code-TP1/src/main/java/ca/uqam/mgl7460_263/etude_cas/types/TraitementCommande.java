package ca.uqam.mgl7460_263.etude_cas.types;

import ca.uqam.mgl7460_263.types.clients.AbonneMQTT;

/**
 * C'est l'interface (le service) qui centralise le traitement des commandes qui ont été soumises
 * à partir de l'application de saisie de commande. On peut y penser comme le "back-office" du site
 * de vente en ligne
 */
public interface TraitementCommande extends AbonneMQTT {

    /**
     * C'est la méthode qui génère la facture pour une commande soumise, avec, possiblement,
     * un taux de réduction sur le prix de liste. Le paramètre tauxRéduction est optionnel
     * @param commande
     * @param tauxReduction
     * @return
     */
    public Facture genererFacture(Commande commande, float...tauxReduction);

    /**
     * Méthode qui met à jour le montant de la facture, sans que le commande n'ai été modifiée (mêmes produits,
     * mêmes quantités). On a besoin de recalculer le montant soit parce on a modifié le taux de réduction,
     * soit parce que les prix unitaires des produits commandés ont été modifiés.
     * @param facture
     * @return
     */
    public float reCalculerMontantFacture(Facture facture);

    /**
     * Pour le moment, on génère un nouveau bon de livraison "from scratch" à partir de la commande.
     * Nous raffinerons cette méthode aux TPs suivants (2 et 3)
     * @param bonLivraison
     * @return
     */
    public BonLivraison mettreAJourBonLivraison(BonLivraison bonLivraison);

    /**
     * On peut générer un bon de livraison pour une commande dont la facture a été payée
     * @param commande
     * @return
     */
    public BonLivraison genererBonLivraison(Commande commande);
}
