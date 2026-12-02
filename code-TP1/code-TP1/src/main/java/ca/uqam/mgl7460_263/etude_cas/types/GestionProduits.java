package ca.uqam.mgl7460_263.etude_cas.types;

import ca.uqam.mgl7460_263.types.clients.AnnonceurMQTT;

/**
 * Service de gestion de produits. Pour le moment on prévoit juste la gestion de
 * produits existants: pas de définition (ajouts) ou retraits de produits du
 * catalogue.
 *
 * Cette interface NE DOIT PAS ÊTRE IMPLÉMENTÉE POUR LE TP1
 */
public interface GestionProduits extends AnnonceurMQTT {

    /**
     * Modifie le prix unitaire de produit à nouveauPrix. Cela peut
     * modifier les prix des commandes pas encore livrées (mettons!)
     * @param produit
     * @param nouveauPrix
     */
    public void modifierPrixUnitaire(Produit produit, float nouveauPrix);

    /**
     * Modifie l'inventaire du produit en augmentant la qyantité en inventaire de
     * 'augmentation'.
     * @param produit
     * @param augmentation
     */
    public void augmenterInventaireProduit(Produit produit, int augmentation);

    /**
     * diminie l'inventaire du produit d'une quantité équivalente à baisse
     * @param produit
     * @param baisse
     */
    public void diminuerInventaireProduit(Produit produit, int baisse);
}
